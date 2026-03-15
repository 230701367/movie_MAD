package com.example.movie

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val basicBtn = findViewById<Button>(R.id.basicBtn)
        val additionalBtn = findViewById<Button>(R.id.additionalBtn)

        basicBtn.setOnClickListener {
            loadFragment(MovieBasicFragment())
        }

        additionalBtn.setOnClickListener {
            loadFragment(MovieAdditionalFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {

        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fragmentContainer, fragment)
        transaction.commit()
    }
}