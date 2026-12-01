package com.example.panarinkk_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editLogin: EditText = view.findViewById(R.id.edit_login)
        val editPassword: EditText = view.findViewById(R.id.edit_password)

        view.findViewById<AppCompatButton>(R.id.btn_login).setOnClickListener {
            val login = editLogin.text.toString().trim()
            val password = editPassword.text.toString().trim()
            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), R.string.login_required, Toast.LENGTH_SHORT).show()
            } else {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, CalculatorFragment())
                    .addToBackStack(null)
                    .commit()
            }
        }
    }
}
