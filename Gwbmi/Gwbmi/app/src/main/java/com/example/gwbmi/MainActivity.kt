package com.example.gwbmi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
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



        val startCount: Button = findViewById(R.id.button)
        val weightInput: EditText = findViewById(R.id.editTextNumber)
        val heightInput: EditText = findViewById(R.id.editTextNumber2)

        startCount.setOnClickListener {
            val wString = weightInput.text.toString()
            val hString = heightInput.text.toString()

            if (wString.isNotEmpty() && hString.isNotEmpty()) {
                val weight = wString.toFloat()
                val height = hString.toFloat()

                if (height > 0) {
                    val bmi = weight / (height * height)

                    Toast.makeText(this, "Your BMI is $bmi", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter weight and height", Toast.LENGTH_SHORT).show()
            }
        }
    }
}