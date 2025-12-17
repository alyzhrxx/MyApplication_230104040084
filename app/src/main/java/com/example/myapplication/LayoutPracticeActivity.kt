package com.example.helloworldapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LayoutPracticeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_practice)

        val tvHello = findViewById<TextView>(R.id.tvHello)
        val btnGuideline = findViewById<Button>(R.id.btnGuideline)
        val btnOne = findViewById<Button>(R.id.btnOne)
        val btnTwo = findViewById<Button>(R.id.btnTwo)
        val btnThree = findViewById<Button>(R.id.btnThree)

        // Ambil nama dari MainActivity
        val name = intent.getStringExtra("USERNAME") ?: "User"
        tvHello.text = "Hello, $name 👋"

        btnGuideline.setOnClickListener {
            val intent = Intent(this, ConstraintHelloActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }

        btnOne.setOnClickListener {
            val intent = Intent(this, RelativeHelloActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }

        btnTwo.setOnClickListener {
            val intent = Intent(this, LinearHelloActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }

        btnThree.setOnClickListener {
            val intent = Intent(this, FrameHelloActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }
    }
}
