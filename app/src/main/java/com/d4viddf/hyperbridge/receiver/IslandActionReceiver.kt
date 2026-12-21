package com.d4viddf.hyperbridge.receiver

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.d4viddf.hyperbridge.service.NotificationReaderService

/**
 * Runs a background action of the source notification (mark as read, archive, delete...) and
 * then retires the island. Without this the island only closes when the source app removes its
 * own notification, which never happens when "remove original notification" already removed it.
 */
class IslandActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        @Suppress("DEPRECATION")
        val original = intent.getParcelableExtra<PendingIntent>(EXTRA_PENDING_INTENT)
        val sourceKey = intent.getStringExtra(EXTRA_SOURCE_KEY)
        try {
            original?.send()
        } catch (e: PendingIntent.CanceledException) {
            Log.e("HyperBridge", "Island action intent was canceled", e)
        }
        if (sourceKey != null) {
            NotificationReaderService.instance?.dismissIslandAfterAction(sourceKey)
        }
    }

    companion object {
        const val EXTRA_PENDING_INTENT = "pending_intent"
        const val EXTRA_SOURCE_KEY = "source_key"

        /**
         * Wraps a notification action so the island closes after it runs. Activity actions are
         * left untouched: starting an activity from a broadcast trampoline is blocked on API 31+.
         */
        fun wrap(context: Context, original: PendingIntent, sourceKey: String, requestKey: String): PendingIntent {
            if (original.isActivity) return original
            val intent = Intent(context, IslandActionReceiver::class.java).apply {
                putExtra(EXTRA_PENDING_INTENT, original)
                putExtra(EXTRA_SOURCE_KEY, sourceKey)
            }
            return PendingIntent.getBroadcast(
                context,
                "$sourceKey|$requestKey".hashCode(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }
    }
}
