package com.example.layoutlab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLinear).setOnClickListener {
            startActivity(Intent(this, LinearLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnTable).setOnClickListener {
            startActivity(Intent(this, TableLayoutActivity::class.java))
        }
        findViewById<Button>(R.id.btnConstraint1).setOnClickListener {
            startActivity(Intent(this, ConstraintLayout1Activity::class.java))
        }
        findViewById<Button>(R.id.btnConstraint2).setOnClickListener {
            startActivity(Intent(this, ConstraintLayout2Activity::class.java))
        }
        findViewById<Button>(R.id.btnCompose).setOnClickListener {
            startActivity(Intent(this, ComposeActivity::class.java))
        }
    }
}
