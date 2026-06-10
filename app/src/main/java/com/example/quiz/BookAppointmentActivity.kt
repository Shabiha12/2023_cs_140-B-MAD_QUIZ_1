package com.example.smartappointmentbooking

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class BookAppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        val name = findViewById<EditText>(R.id.etName)
        val phone = findViewById<EditText>(R.id.etPhone)
        val email = findViewById<EditText>(R.id.etEmail)
        val spinner = findViewById<Spinner>(R.id.spinnerType)
        val check = findViewById<CheckBox>(R.id.checkTerms)
        val btn = findViewById<Button>(R.id.btnConfirm)

        val options = arrayOf(
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )

        spinner.adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, options)

        btn.setOnClickListener {

            if(name.text.isEmpty())
            {
                name.error="Enter Name"
                return@setOnClickListener
            }

            if(phone.text.isEmpty())
            {
                phone.error="Enter Phone"
                return@setOnClickListener
            }

            if(email.text.isEmpty())
            {
                email.error="Enter Email"
                return@setOnClickListener
            }

            if(!check.isChecked)
            {
                Toast.makeText(this,"Accept Terms",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ConfirmationActivity::class.java)

            intent.putExtra("name",name.text.toString())
            intent.putExtra("phone",phone.text.toString())
            intent.putExtra("email",email.text.toString())
            intent.putExtra("type",spinner.selectedItem.toString())

            startActivity(intent)
        }
    }
}