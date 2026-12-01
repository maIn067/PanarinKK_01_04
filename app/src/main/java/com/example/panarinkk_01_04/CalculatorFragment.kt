package com.example.panarinkk_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class CalculatorFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_calculator, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val textSum: TextView = view.findViewById(R.id.text_sum)
        val seekSum: SeekBar = view.findViewById(R.id.seek_sum)
        val editMonths: EditText = view.findViewById(R.id.edit_months)

        textSum.text = getString(R.string.amount_in_rubles, 30_000 + seekSum.progress)

        seekSum.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                textSum.text = getString(R.string.amount_in_rubles, 30_000 + progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {}

            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        view.findViewById<AppCompatButton>(R.id.btn_calculate).setOnClickListener {
            val months = editMonths.text.toString().toIntOrNull()
            if (months == null || months <= 0) {
                Toast.makeText(requireContext(), R.string.term_description, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sum = 30_000 + seekSum.progress
            val part = sum.toDouble() / months
            val firstPayment = part + sum * 0.059
            var payment = formatPayment(firstPayment)

            if (months > 12) {
                val secondPayment = part + (sum - part * 12) * 0.051

                var lastMonth = months
                if (lastMonth > 24) {
                    lastMonth = 24
                }

                val firstPeriod = getString(R.string.payment_period, 1, 12, payment)
                val secondPeriod = getString(
                    R.string.payment_period, 13, lastMonth, formatPayment(secondPayment)
                )
                payment = "$firstPeriod\n$secondPeriod"
            }

            if (months > 24) {
                val thirdPayment = part + (sum - part * 24) * 0.042
                val thirdPeriod = getString(
                    R.string.payment_period, 25, months, formatPayment(thirdPayment)
                )
                payment += "\n$thirdPeriod"
            }

            val bundle = Bundle()
            bundle.putInt("sum", sum)
            bundle.putInt("months", months)
            bundle.putString("payment", payment)

            val resultFragment = ResultFragment()
            resultFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }

        view.findViewById<AppCompatButton>(R.id.btn_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun formatPayment(payment: Double): String {
        return getString(R.string.payment_in_thousands, payment / 1000)
    }
}
