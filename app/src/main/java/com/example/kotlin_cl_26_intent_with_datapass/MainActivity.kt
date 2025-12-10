package com.example.kotlin_cl_26_intent_with_datapass

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView
import androidx.core.graphics.drawable.toBitmap

class MainActivity : AppCompatActivity() {

    lateinit var etId: EditText
    lateinit var etName: EditText
    lateinit var etRoll: EditText

    lateinit var btnSend: Button

    lateinit var etMobile: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etId = findViewById(R.id.etId)
        etName = findViewById(R.id.etName)
        etRoll = findViewById(R.id.etRoll)
        btnSend = findViewById(R.id.btnSend)

        etMobile= findViewById(R.id.etmobile)

        val imageView=findViewById<ImageView>(R.id.imageView)
        btnSend.setOnClickListener {

            val bundle = Bundle()
            bundle.putString("id", etId.text.toString())
            bundle.putString("name", etName.text.toString())
            bundle.putString("roll", etRoll.text.toString())
            bundle.putString("mobile", etMobile.text.toString())

            val bitmap=imageView.drawable.toBitmap()

            val intent = Intent(this, SecondActivity::class.java)

            intent.putExtras(bundle)
            intent.putExtra("image",bitmap)

            startActivity(intent)


        }

    }
}