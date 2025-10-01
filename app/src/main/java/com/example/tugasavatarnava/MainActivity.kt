package com.example.tugasavatarnava

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.CheckBox
import android.widget.ImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val checkBrow = findViewById<CheckBox>(R.id.idBrowCheck)
        val checkEye = findViewById<CheckBox>(R.id.idEyeCheck)
        val checkNose = findViewById<CheckBox>(R.id.idNoseCheck)
        val checkMouth = findViewById<CheckBox>(R.id.idMouthCheck)

        val brow = findViewById<ImageView>(R.id.idBrow)
        val eye = findViewById<ImageView>(R.id.idEye)
        val nose = findViewById<ImageView>(R.id.idNose)
        val mouth = findViewById<ImageView>(R.id.idMouth)

        checkBrow.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                brow.visibility = View.VISIBLE
            } else {
                brow.visibility = View.INVISIBLE
            }
        }
        checkEye.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                eye.visibility = View.VISIBLE
            } else {
                eye.visibility = View.INVISIBLE
            }
        }
        checkNose.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                nose.visibility = View.VISIBLE
            } else {
                nose.visibility = View.INVISIBLE
            }
        }
        checkMouth.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                mouth.visibility = View.VISIBLE
            } else {
                mouth.visibility = View.INVISIBLE
            }
        }


    }
}