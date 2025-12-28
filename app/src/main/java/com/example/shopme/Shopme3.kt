package com.example.shopme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Shopme3 : AppCompatActivity() {



    private lateinit var selectedCourses: List<String>
    private lateinit var coursePrices: List<Int>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shopme3)


// Retrieve selected courses and prices from previous activity
        selectedCourses = intent.getStringArrayListExtra("selectedCourses") ?: listOf()
        coursePrices = intent.getIntegerArrayListExtra("coursePrices") ?: listOf()

        // Display courses, prices, and total with discount and VAT
        displaySelectedCourses()




    }

    private fun displaySelectedCourses() {
        // Display area for courses
        val courseDisplay = findViewById<TextView>(R.id.answer1)
        // TextView for total amount
        val totalAmountTextView = findViewById<TextView>(R.id.answer2)
        // TextView for discount message
        val discountMessageTextView = findViewById<TextView>(R.id.answer33)
        // TextView for VAT amount
        val vatTextView = findViewById<TextView>(R.id.answer34)

        // Display each selected course with its price
        val displayText = selectedCourses.zip(coursePrices).joinToString("\n") { (course, price) ->
            "$course - R$price"
        }
        courseDisplay.text = displayText

        // Calculate the total and apply discounts
        var total = coursePrices.sum()


        // Display total amount with VAT and discount message
        totalAmountTextView.text = "R$total"
    }
}


