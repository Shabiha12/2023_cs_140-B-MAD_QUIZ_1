package com.example.smartappointmentbooking

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val result = findViewById<TextView>(R.id.tvResult)

        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val email = intent.getStringExtra("email")
        val type = intent.getStringExtra("type")

        result.text =
            "Appointment Confirmed\n\n"+
                    "Name: $name\n"+
                    "Phone: $phone\n"+
                    "Email: $email\n"+
                    "Type: $type"
    }
}