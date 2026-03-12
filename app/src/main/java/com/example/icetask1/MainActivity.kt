package com.example.icetask1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val firstName = "Schekina"
        val lastName = "Ngulungu"
        val address = "Muizenberg"
        val isMale = true
        val dayOfBirth = 24
        val monthOfBirth = 2
        val yearOfBirth = 2006

        println("Salutaions to {$firstName}, {$lastName} you're residing in {$address} " +
                "you are a {$isMale}" +
                "you were born on {$dayOfBirth} {$monthOfBirth} {$yearOfBirth}")

        // Calculations
        val currentYear = 2026
        val currentMonth = 3
        val currentDay = 12

        val age = currentYear - yearOfBirth
        val yearsTo100 = 100 - age
        val ageInMonths = age * 12 + (currentMonth - monthOfBirth)
        val ageInDays = age * 365 + (currentMonth - monthOfBirth) * 30 + (currentDay - dayOfBirth)
        val remainder = 5 % age

        println("Your age in years is $age")
        println("Years to 100: $yearsTo100")
        println("Your age in months is $ageInMonths")
        println("Your age in days is $ageInDays")
        println("The remainder of your age in years divided by 5 is $remainder")

        val rootView = findViewById<android.view.View>(R.id.main)
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}
