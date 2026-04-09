package com.example.carshopapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

// The single Activity that hosts all 3 fragments
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Load the main layout which contains the fragment container
        setContentView(R.layout.activity_main)

        // Only load ShopFragment on first launch, not on screen rotation
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ShopFragment())
                .commit()
        }
    }
}
