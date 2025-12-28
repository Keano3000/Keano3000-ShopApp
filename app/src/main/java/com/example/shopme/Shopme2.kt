package com.example.shopme

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class Shopme2 : AppCompatActivity() {

    private val selectedCourses = mutableListOf<Pair<String, Int>>()



    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shopme2)


        // Map buttons to courses and their prices
        val courseButtons = mapOf(
            R.id.HatZ to Pair("Hats", 100),
            R.id.ShirtZ to Pair("Shirts", 500),
            R.id.PantsZ to Pair("Pants", 400),
            R.id.ShoeZ to Pair("Shoes", 500),

        )

        // Set click listeners for course buttons
        courseButtons.forEach { (buttonId, courseInfo) ->
            val (courseName, coursePrice) = courseInfo
            findViewById<Button>(buttonId).setOnClickListener {
                addCourseToCart(courseName, coursePrice)
            }
        }



        // Go to Cart button functionality
        findViewById<Button>(R.id.NextP).setOnClickListener {
            val intent = Intent(this, Shopme3::class.java)

            // Pass course names and prices as lists
            val courseNames = selectedCourses.map { it.first }
            val coursePrices = selectedCourses.map { it.second }
            intent.putStringArrayListExtra("selectedCourses", ArrayList(courseNames))
            intent.putIntegerArrayListExtra("coursePrices", ArrayList(coursePrices))

            startActivity(intent)
        }
    }

    private fun addCourseToCart(course: String, price: Int) {
        selectedCourses.add(course to price)
        Toast.makeText(this, "$course added to cart", Toast.LENGTH_SHORT).show()
    }
}







