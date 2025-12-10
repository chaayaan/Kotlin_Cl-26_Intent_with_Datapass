package com.example.kotlin_cl_26_intent_with_datapass

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {

    lateinit var tvId : TextView
    lateinit var tvName : TextView
    lateinit var tvRoll : TextView
    lateinit var imageView : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        tvId = findViewById(R.id.tvId)
        tvName = findViewById(R.id.tvName)
        tvRoll= findViewById(R.id.tvRoll)
        imageView = findViewById<ImageView>(R.id.imageView2)

        val holddata = intent.extras


        if (holddata != null){
            tvId.text = "id = ${holddata.getString("id")}"
            tvName.text = "Name = ${holddata.getString("name")}"
            tvRoll.text = "RollNo = ${holddata.getString("roll")}"

            val bitmap = intent.getParcelableExtra<Bitmap>("image")
            imageView.setImageBitmap(bitmap)
        }

    }
}