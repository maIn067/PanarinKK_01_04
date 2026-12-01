package com.example.panarinkk_01_04

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val editLogin: EditText = findViewById(R.id.edit_login)
        val editPassword: EditText = findViewById(R.id.edit_password)
        findViewById<AppCompatButton>(R.id.btn_login).setOnClickListener {
            val login = editLogin.text.toString().trim()
            val password = editPassword.text.toString().trim()
            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.login_required, Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CalculatorActivity::class.java))
            }
        }
    }
}