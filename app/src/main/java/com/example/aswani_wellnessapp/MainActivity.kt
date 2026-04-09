package com.example.aswani_wellnessapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    private var myInterstitialAd : InterstitialAd? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //intializes mobile ads
        MobileAds.initialize(this)

//        inertstitial ad sun
        loadInterstitialAd()
        //variabloe for UI view to show the ad
        val adView : AdView = findViewById(R.id.adview)

        val adRequest = AdRequest.Builder().build()


        //show the ad
        adView.loadAd(adRequest)

        val healthyRecipesBtn : Button = findViewById(R.id.healthy_recipes)

        //
        healthyRecipesBtn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity2 ::class.java)
            startActivity(intent)
            showInterstitialAd()
        }

        //nutrition advice
        val nutritionAdviceBtn : Button = findViewById(R.id.nutrition_advice)
        //listener
        nutritionAdviceBtn.setOnClickListener {
            val intent = Intent(applicationContext, NutrtionAdviceActivity::class.java)
            startActivity(intent)
            showInterstitialAd()

        }



        //end of contact us btn
        val meditationBtn : Button = findViewById(R.id.meditation)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationsActivity::class.java)
            startActivity(intent)
        }
        val hydrationBtn : Button = findViewById(R.id.hydration_alert)
        hydrationBtn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }
        val startExerciseBtn : Button = findViewById(R.id.start_exercise)
        startExerciseBtn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }
        val dailymotivationBtn : Button = findViewById(R.id.daily_motivation)
        dailymotivationBtn.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivationsActivity::class.java)
            startActivity(intent)
        }
        val aboutusBtn : Button = findViewById(R.id.about_us)
        aboutusBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
        val checkprogressBtn : Button = findViewById(R.id.check_progress)
        checkprogressBtn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }
        val ourservicesBtn : Button = findViewById(R.id.services)
        ourservicesBtn.setOnClickListener {
            val intent = Intent(applicationContext, OurServicesActivity::class.java)
            startActivity(intent)
        }
        val signupBtn : Button = findViewById(R.id.sign_up)
        signupBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        val weeklygoalsBtn : Button = findViewById(R.id.weekly_goals)
        weeklygoalsBtn.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }
        val contactUsBtn : Button = findViewById(R.id.contact_us)
        contactUsBtn.setOnClickListener {
            val intent= Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }







    }

    fun loadInterstitialAd(){
        //request ad form admob
        val adRequest = AdRequest.Builder().build()
        //function to laod
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad
                }

                override fun onAdFailedToLoad(p0: LoadAdError) {
                    myInterstitialAd = null

                }
            }
        )

    }


    fun showInterstitialAd() {
        if (myInterstitialAd != null){
            myInterstitialAd?.show(this)
        }else{
            Toast.makeText(this,"Interstitial Ad failed to load", Toast.LENGTH_SHORT)

        }
    }


//    fun notificationBtn(context: Context){
//        if(Build.VERSION.SDK_INT>= Build.VERSION_CODES.O){
//            val name="AswaniWellness"
//            val descriptionText ="Drink water man drink water !!!"
//            val importance = NotificationManager.IMPORTANCE_HIGH
//            val channel = NotificationChannel("CHANNEL_ID",name,importance).apply {
//                description=descriptionText
//            }
//            val notificationManager: NotificationManager=
//                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
//
//            notificationManager.createNotificationChannel(channel)
//        }
//    }
}


