package com.example.panarinkk_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sum = arguments?.getInt("sum", 0) ?: 0
        val months = arguments?.getInt("months", 0) ?: 0
        val payment = arguments?.getString("payment").orEmpty()

        view.findViewById<TextView>(R.id.result_sum).text = getString(R.string.result_amount, sum)
        view.findViewById<TextView>(R.id.result_months).text = getString(R.string.result_term, months)
        view.findViewById<TextView>(R.id.result_payment).text =
            getString(R.string.result_payment_text, payment)

        view.findViewById<AppCompatButton>(R.id.btn_registration).setOnClickListener {
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }
}
