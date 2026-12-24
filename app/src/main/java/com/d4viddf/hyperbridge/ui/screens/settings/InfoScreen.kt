package com.d4viddf.hyperbridge.ui.screens.settings

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LowPriority
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SettingsSuggest
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFlexibleTopAppBar
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import androidx.core.os.LocaleListCompat
import com.d4viddf.hyperbridge.R
import com.d4viddf.hyperbridge.ui.theme.HyperBridgeTheme
import com.d4viddf.hyperbridge.util.DocumentationUrls
import com.d4viddf.hyperbridge.util.parseBold

@Composable
fun InfoScreen(
    onBack: () -> Unit = {},
    onSetupClick: () -> Unit = {},
    onLicensesClick: () -> Unit = {},
    onBehaviorClick: () -> Unit = {},
    onGlobalSettingsClick: () -> Unit = {},
    onHistoryClick: () -> Unit = {},
    onBlocklistClick: () -> Unit = {},
    onBackupClick: () -> Unit = {},
    onBugReportClick: () -> Unit = {},
    onFloatingSetupClick: () -> Unit = {},
    onDiagnosticsClick: () -> Unit = {},
    showBackButton: Boolean = true,
    selectedItemKey: String? = null
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    var showLanguageDialog by remember { mutableStateOf(false) }

    val appVersion = remember {
        try { context.packageManager?.getPackageInfo(context.packageName, 0)?.versionName ?: "1.0.0" }
        catch (_: Throwable) { "1.0.0" }
    }

    val appIconBitmap = remember(context) {
        try { context.packageManager?.getApplicationIcon(context.packageName)?.toBitmap()?.asImageBitmap() }
        catch (_: Throwable) { null }
    }

    Scaffold(
        modifier = if (showBackButton) {
            Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
        } else {
            Modifier
        },
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            if (showBackButton) {
                MediumFlexibleTopAppBar(
                    title = { Text(stringResource(R.string.settings), fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        FilledTonalIconButton(
                            onClick = onBack,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                            )
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                        }
                    },
                    scrollBehavior = scrollBehavior,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- HEADER ---
            Spacer(modifier = Modifier.height(16.dp))
            if (appIconBitmap != null) {
                Image(
                    bitmap = appIconBitmap,
                    contentDescription = stringResource(R.string.logo_desc),
                    modifier = Modifier.size(96.dp).padding(bottom = 12.dp)
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = stringResource(R.string.logo_desc),
                    modifier = Modifier
                        .size(80.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                        .padding(16.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                text = stringResource(R.string.developer_credit),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.version_template, appVersion),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(32.dp))

            // --- CONFIGURATION GROUP ---
            SettingsSection(
                title = stringResource(R.string.group_configuration),
                selectedKey = selectedItemKey,
                items = listOf(
                    SettingsItemData(Icons.Default.Tune, stringResource(R.string.global_settings), stringResource(R.string.global_settings_desc), key = "GLOBAL_SETTINGS", onClick = onGlobalSettingsClick),
                    SettingsItemData(Icons.Default.SettingsSuggest, stringResource(R.string.floating_setup_title), stringResource(R.string.floating_setup_settings_subtitle), key = "FLOATING_SETUP", onClick = onFloatingSetupClick),
                    SettingsItemData(Icons.Default.LowPriority, stringResource(R.string.limit_strategy), stringResource(R.string.limit_desc), key = "BEHAVIOR", onClick = onBehaviorClick),
                    SettingsItemData(Icons.Default.Block, stringResource(R.string.blocked_terms), stringResource(R.string.spoiler_subtitle), key = "GLOBAL_BLOCKLIST", onClick = onBlocklistClick),
                    SettingsItemData(Icons.Default.Save, stringResource(R.string.backup_restore_title), stringResource(R.string.backup_section_title), key = "BACKUP", onClick = onBackupClick)
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- GUIDES GROUP ---
            SettingsSection(
                title = stringResource(R.string.group_guides),
                selectedKey = selectedItemKey,
                items = listOf(
                    SettingsItemData(
                        Icons.Default.SettingsSuggest,
                        stringResource(R.string.system_setup),
                        stringResource(R.string.system_setup_subtitle),
                        key = "SETUP_HEALTH",
                        onClick = onSetupClick
                    ),
                    SettingsItemData(
                        Icons.AutoMirrored.Filled.MenuBook,
                        stringResource(R.string.documentation_title),
                        stringResource(R.string.documentation_subtitle)
                    ) {
                        uriHandler.openUri(DocumentationUrls.DOCS)
                    },
                    SettingsItemData(
                        Icons.Default.Code,
                        stringResource(R.string.diagnostics_title),
                        stringResource(R.string.diagnostics_subtitle),
                        key = "DIAGNOSTICS",
                        onClick = onDiagnosticsClick
                    ),
                    SettingsItemData(
                        Icons.Default.BugReport,
                        stringResource(R.string.bug_report_title),
                        stringResource(R.string.bug_report_entry_subtitle),
                        key = "BUG_REPORT",
                        onClick = onBugReportClick
                    )
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- ABOUT GROUP ---
            SettingsSection(
                title = stringResource(R.string.group_about),
                selectedKey = selectedItemKey,
                items = listOf(
                    SettingsItemData(Icons.Default.Language, stringResource(R.string.language), stringResource(R.string.language_desc)) { showLanguageDialog = true },
                    SettingsItemData(Icons.Default.Person, stringResource(R.string.developer), stringResource(R.string.developer_subtitle)) { uriHandler.openUri("https://d4viddf.com") },
                    SettingsItemData(Icons.Default.History, stringResource(R.string.version_history), "0.1.0 - $appVersion", key = "HISTORY", onClick = onHistoryClick),
                    SettingsItemData(Icons.Default.Code, stringResource(R.string.source_code), stringResource(R.string.source_code_subtitle)) { uriHandler.openUri("https://github.com/D4vidDf/HyperBridge") },
                    SettingsItemData(Icons.Default.Description, stringResource(R.string.licenses), stringResource(R.string.licenses_subtitle), key = "LICENSES", onClick = onLicensesClick),
                    SettingsItemData(Icons.Default.Security, stringResource(R.string.privacy_policy_title), stringResource(R.string.privacy_policy_subtitle)) { uriHandler.openUri(DocumentationUrls.PRIVACY_POLICY) }
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- SPECIAL THANKS ---
            SettingsSection(
                title = stringResource(R.string.special_thanks),
                selectedKey = selectedItemKey,
                items = listOf(
                    SettingsItemData(
                        Icons.Default.Favorite,
                        stringResource(R.string.xmsf_workaround_credit_title),
                        stringResource(R.string.xmsf_workaround_credit_subtitle)
                    ) {
                        uriHandler.openUri("https://www.coolapk1s.com/feed/70418983")
                    },
                    SettingsItemData(
                        Icons.Default.Favorite,
                        stringResource(R.string.sykeptical_credit_title),
                        stringResource(R.string.sykeptical_credit_subtitle)
                    ) {
                        uriHandler.openUri("https://github.com/SykepticalS")
                    }
                )
            )


            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = stringResource(R.string.footer_made_with_love).parseBold(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    if (showLanguageDialog) {
        LanguageSelectorDialog(onDismiss = { showLanguageDialog = false})
    }
}

// --- COMPONENTS ---

data class SettingsItemData(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val key: String? = null,
    val onClick: () -> Unit
)

@Composable
fun SettingsSection(
    title: String,
    items: List<SettingsItemData>,
    selectedKey: String? = null
) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            items.forEachIndexed { index, item ->
                val shape = getSettingsShape(items.size, index)
                val isSelected = item.key != null && item.key == selectedKey
                SettingsOptionCard(item, shape, isSelected = isSelected)
            }
        }
    }
}

@Composable
fun SettingsOptionCard(
    item: SettingsItemData,
    shape: Shape,
    isSelected: Boolean = false
) {
    val containerColor = if (isSelected) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
    } else {
        MaterialTheme.colorScheme.surfaceContainer
    }
    Card(
        onClick = item.onClick,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = if (isSelected) {
            androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        } else null,
        shape = shape,
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 72.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(item.icon, null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    item.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                )
                Text(
                    item.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.AutoMirrored.Rounded.ArrowForwardIos,
                null,
                modifier = Modifier.size(16.dp),
                tint = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                }
            )
        }
    }
}

// --- SHAPE LOGIC (Copied from ThemeCreator) ---

fun getSettingsShape(groupSize: Int, index: Int): Shape {
    if (groupSize <= 1) return RoundedCornerShape(24.dp)
    val large = 24.dp
    val small = 4.dp
    return when (index) {
        0 -> RoundedCornerShape(topStart = large, topEnd = large, bottomEnd = small, bottomStart = small)
        groupSize - 1 -> RoundedCornerShape(topStart = small, topEnd = small, bottomEnd = large, bottomStart = large)
        else -> RoundedCornerShape(small)
    }
}

// --- DIALOGS ---

@Composable
fun LanguageSelectorDialog(onDismiss: () -> Unit) {
    val languages = mapOf(
        stringResource(R.string.system_default) to "",
        "العربية" to "ar",
        "Bahasa Indonesia" to "id",
        "Čeština" to "cs",              // Added (Czech)
        "Deutsch" to "de",
        "English" to "en",
        "Español" to "es",
        "Français" to "fr",             // Added (French)
        "Italiano" to "it",             // Added (Italian)
        "Magyar" to "hu",               // Added (Hungarian)
        "日本語" to "ja",               // Added (Japanese)
        "Português (BR)" to "pt-BR",
        "Polski" to "pl",
        "Slovenčina" to "sk",
        "简体中文 (CN)" to "zh-CN",     // Added (Simplified Chinese)
        "繁體中文 (TW)" to "zh-TW",     // Added (Traditional Chinese)
        "Korean" to "ko",
        "Русский" to "ru",
        "Türkçe" to "tr",
        "Українська" to "uk"
    )
    val currentAppLocales = AppCompatDelegate.getApplicationLocales()
    val initialTag = if (!currentAppLocales.isEmpty) currentAppLocales.toLanguageTags().split(",")[0] else ""
    val bestMatchKey = languages.entries.find { (_, tag) -> tag.isNotEmpty() && initialTag.startsWith(tag) }?.value ?: ""
    var selectedTag by remember { mutableStateOf(bestMatchKey) }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Default.Language, null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text(stringResource(R.string.language)) },
        text = {
            Column(Modifier.fillMaxWidth()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Column(
                    modifier = Modifier
                        .heightIn(max = 300.dp)
                        .verticalScroll(rememberScrollState())
                        .selectableGroup()
                ) {
                    languages.forEach { (name, tag) ->
                        val isSelected = (tag == selectedTag)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .selectable(
                                    selected = isSelected,
                                    onClick = { selectedTag = tag },
                                    role = Role.RadioButton
                                )
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = isSelected, onClick = null)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = name,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val appLocale = if (selectedTag.isEmpty()) LocaleListCompat.getEmptyLocaleList() else LocaleListCompat.forLanguageTags(selectedTag)
                    AppCompatDelegate.setApplicationLocales(appLocale)
                    onDismiss()
                }
            ) { Text(stringResource(R.string.save)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.cancel)) }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun InfoScreenPreview() {
    HyperBridgeTheme {
        InfoScreen(
            onBack = {},
            onSetupClick = {},
            onLicensesClick = {},
            onBehaviorClick = {},
            onGlobalSettingsClick = {},
            onHistoryClick = {},
            onBlocklistClick = {},
            onBackupClick = {},
            onBugReportClick = {},
            onFloatingSetupClick = {},
            onDiagnosticsClick = {}
        )
    }
}