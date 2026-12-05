package com.example.tutorial2aishahnabila

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun convertValue(view: View) {
        val milesInput = findViewById<EditText>(R.id.editMiles)
        val resultText = findViewById<TextView>(R.id.txtResult)
        val input = milesInput.text.toString().trim()

        val miles = input.toDoubleOrNull()
        if (miles != null && miles >= 0.0) {
            val kilometres = miles * 1.60934
            resultText.text = "$miles Miles = %.2f KM".format(kilometres)
        } else {
            resultText.text = "Please enter a valid number."
        }
    }
}