package com.junaid.ai

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.junaid.ai.proactive.ProactiveWorker

class JunaidApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
        ProactiveWorker.schedule(this)
    }

    private fun createNotificationChannels() {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel(
                CHANNEL_REMINDERS,
                "Smart Reminders",
                NotificationManager.IMPORTANCE_HIGH
            )
        )
        nm.createNotificationChannel(
            NotificationChannel(
                CHANNEL_VOICE_SERVICE,
                "Active Voice Session",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Shows microphone status in the top bar while JUNAID AI listens and talks in the background"
                setSound(null, null)
                enableVibration(false)
                setShowBadge(false)
                lockscreenVisibility = android.app.Notification.VISIBILITY_PUBLIC
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(
                CHANNEL_PROACTIVE,
                "Proactive Follow-Ups",
                NotificationManager.IMPORTANCE_DEFAULT
            )
        )
    }

    companion object {
        const val CHANNEL_REMINDERS = "junaid_reminders"
        const val CHANNEL_VOICE_SERVICE = "junaid_voice_service_v2"
        const val CHANNEL_PROACTIVE = "junaid_proactive"
    }
}
