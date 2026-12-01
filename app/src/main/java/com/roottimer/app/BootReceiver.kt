package com.roottimer.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.SystemClock
import androidx.work.WorkManager

/** Records boot time for the manual-run settling guard. Never starts root work. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val prefs = context.getSharedPreferences(Prefs.NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putLong(Prefs.BOOT_AT_ELAPSED, SystemClock.elapsedRealtime())
            .putBoolean(Prefs.AUTO_ROOT, false)
            .apply()
        // Cancel any queued job left by an older app version.
        WorkManager.getInstance(context).cancelUniqueWork("auto_root")
    }
}
