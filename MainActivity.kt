package com.example.firstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var onClickListener: () -> Unit

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val subject1 = findViewById<EditText>(R.id.sub1)
        val subject2 = findViewById<EditText>(R.id.sub2)
        val subject3 = findViewById<EditText>(R.id.sub3)
        val buttononclick = findViewById<Button>(R.id.confirm_button)

        buttononclick.setOnClickListener {
            val mark1 = subject1.text.toString().toDouble()
            val mark2 = subject2.text.toString().toDouble()
            val mark3 = subject3.text.toString().toDouble()
            val total = mark1 + mark2 + mark3
            val avg = total / 3
            val cgpa = avg / 10
            val result = "Calculated CGPA: ${String.format("%.2f", cgpa)}"
            Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
        }
    }
}
