package com.example.wellnessapp_mike

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
//    local variable to hold ads
    private var mInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        initialize banner ads
        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adview)
        val adrequest= AdRequest.Builder().build()
        adView.loadAd(adrequest)

//        Initialize interstitial ads
        loadInterstitialAd()


//        find view by id
        val healthyRecipe =findViewById<Button>(R.id.healthy_recipe);
        healthyRecipe.setOnClickListener {
            val intent  = Intent(applicationContext, HealthyRecipe::class.java)
            startActivity(intent)
            showInterstitialAd()

        }
//        find view by id of the nutrition value
        val nutritionAdvice =findViewById<Button>(R.id.nutrition_advice);
        nutritionAdvice.setOnClickListener {
            val intent  = Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(intent)}
        val meditation =findViewById<Button>(R.id.meditation);
        meditation.setOnClickListener {
            val intent  = Intent(applicationContext, Meditation::class.java)
            startActivity(intent)}

        val startExercise =findViewById<Button>(R.id.start_exercise);
        startExercise.setOnClickListener {
            val intent  = Intent(applicationContext, StartExercice::class.java)
            startActivity(intent)}
        val dailyMotivation =findViewById<Button>(R.id.daily_motivation);
        dailyMotivation.setOnClickListener {
            val intent  = Intent(applicationContext, DailyMotivation::class.java)
            startActivity(intent)}
        val hydrationAlert =findViewById<Button>(R.id.hydration_alert);
        hydrationAlert.setOnClickListener {
            val intent  = Intent(applicationContext, DailyMotivation::class.java)
            startActivity(intent)
        }


    }
//    function to initialize interstitial ads
fun loadInterstitialAd(){
    val adRequest = AdRequest.Builder().build()
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                super.onAdLoaded(ad)
                mInterstitialAd = ad;
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                super.onAdFailedToLoad(p0)
                mInterstitialAd = null
            }

        }
    )

}
    fun showInterstitialAd(){
        if (mInterstitialAd != null){
            mInterstitialAd?.show(this)
        }
    }
}