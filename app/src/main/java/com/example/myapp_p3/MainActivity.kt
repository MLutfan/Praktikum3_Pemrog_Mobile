package com.example.myapp_p3

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class MainActivity : AppCompatActivity() {
    private var counter = 0
    private var isNightMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.mainLayout)
        val title = findViewById<TextView>(R.id.Title)
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtAge = findViewById<EditText>(R.id.edtAge)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnAddHobby = findViewById<Button>(R.id.btnAddHobby)
        val edtHobby1 = findViewById<EditText>(R.id.edtHobby1)
        val edtHobby2 = findViewById<EditText>(R.id.edtHobby2)
        val txtCounter = findViewById<TextView>(R.id.txtCounter)
        val btnIncrease = findViewById<Button>(R.id.btnIncrease)
        val btnDecrease = findViewById<Button>(R.id.btnDecrease)
        val switchMode = findViewById<Switch>(R.id.switchMode)

        // Submit data
        btnSubmit.setOnClickListener {
            val name = edtName.text.toString()
            val email = edtEmail.text.toString()
            val age = edtAge.text.toString()
            val counter = txtCounter.text.toString()
            val hobby1 = edtHobby1.text.toString().trim()
            val hobby2 = edtHobby2.text.toString().trim()
            if (edtHobby1.visibility == View.VISIBLE && edtHobby2.visibility == View.VISIBLE) {
                if (hobby1.isNotEmpty() || hobby2.isNotEmpty()) {
                    txtResult.text = "Halo, $name!!!\n"+
                            "Email         : $email\n"+
                            "Usia           : $age\n"+
                            "Counter    : $counter\n"+
                            "Hobi kamu  :\n- $hobby1\n- $hobby2\n"+
                            "Semoga harimu menyenangkan $name :)"
                } else {
                    txtResult.text = "Kamu belum menuliskan hobi!"
                }
            } else {
                txtResult.text = "Klik tombol Tambah Hobi dulu!"
            }
        }
        // Tambah Hobi
        btnAddHobby.setOnClickListener {
            edtHobby1.visibility = View.VISIBLE
            edtHobby2.visibility = View.VISIBLE
        }
        // Counter
        btnIncrease.setOnClickListener {
            counter++
            txtCounter.text = "$counter"
        }
        btnDecrease.setOnClickListener {
            counter--
            txtCounter.text = "$counter"
        }

        // Night Mode Switch
        switchMode.setOnCheckedChangeListener { _, isChecked ->
            isNightMode = isChecked
            if (isNightMode) {
                // Dark Mode
                layout.setBackgroundColor(getColor(R.color.bg_dark))
                title.setTextColor(getColor(R.color.text_dark))
                txtResult.setTextColor(getColor(R.color.text_dark))
                txtCounter.setTextColor(getColor(R.color.text_dark))
                edtName.setTextColor(getColor(R.color.text_dark))
                edtEmail.setTextColor(getColor(R.color.text_dark))
                edtAge.setTextColor(getColor(R.color.text_dark))
                switchMode.setTextColor(getColor(R.color.text_dark))
                edtHobby1.setTextColor(getColor(R.color.text_dark))
                edtHobby2.setTextColor(getColor(R.color.text_dark))
                switchMode.text = "Dark Mode"
            } else {
                // Light Mode
                layout.setBackgroundColor(getColor(R.color.bg_light))
                title.setTextColor(getColor(R.color.text_light))
                txtResult.setTextColor(getColor(R.color.text_light))
                txtCounter.setTextColor(getColor(R.color.text_light))
                edtName.setTextColor(getColor(R.color.text_light))
                edtEmail.setTextColor(getColor(R.color.text_light))
                edtAge.setTextColor(getColor(R.color.text_light))
                switchMode.setTextColor(getColor(R.color.text_light))
                edtHobby1.setTextColor(getColor(R.color.text_light))
                edtHobby2.setTextColor(getColor(R.color.text_light))
                switchMode.text = "Light Mode"
            }
        }
    }
}
