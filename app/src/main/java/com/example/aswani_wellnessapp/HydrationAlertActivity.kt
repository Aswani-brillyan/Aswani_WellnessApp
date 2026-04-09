package com.example.aswani_wellnessapp

import android.Manifest
import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HydrationAlertActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hydration_alert)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code starts here
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.POST_NOTIFICATIONS),
            1
        )

        fun showNotification(context: Context){
            val builder = NotificationCompat.Builder(context,"CHANNEL_ID")
                .setSmallIcon(android.R.drawable.ic_notification_overlay)
                .setContentTitle("U are dying")
                .setContentText("this is a warning!!!")
                .setPriority(NotificationCompat.PRIORITY_MAX)
            with(NotificationManagerCompat.from(context)){
                notify(1,builder.build())
            }
        }

        findViewById<Button>(R.id.notifyBtn).setOnClickListener {
            showNotification(this)
        }
    }

}