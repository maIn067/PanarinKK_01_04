package com.example.panarinkk_01_04

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val sum = intent.getIntExtra("sum", 0)
        val months = intent.getIntExtra("months", 0)
        val payment = intent.getStringExtra("payment").orEmpty()

        findViewById<TextView>(R.id.result_sum).text = getString(R.string.result_amount, sum)
        findViewById<TextView>(R.id.result_months).text = getString(R.string.result_term, months)
        findViewById<TextView>(R.id.result_payment).text =
            getString(R.string.result_payment_text, payment)

        findViewById<AppCompatButton>(R.id.btn_registration).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }
}