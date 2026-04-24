package com.example.yakovlevaan_02_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)
        if (currentFragment == null){
            val newFragment = RegistrationFragment()
            supportFragmentManager.beginTransaction()
                .add(R.id.fragment_container, newFragment)
                .commit()
        }
    }


}