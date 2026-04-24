package com.example.yakovlevaan_02_02

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText

class RegistrationFragment : Fragment() {

    private lateinit var loginEdit: EditText
    private lateinit var passwordEdit: EditText
    private lateinit var startBtn: Button
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_registration, container, false)

        loginEdit = view.findViewById(R.id.login)
        passwordEdit = view.findViewById(R.id.password)
        startBtn = view.findViewById(R.id.start_btn)
        prefs = requireContext().getSharedPreferences("prefs_app", Context.MODE_PRIVATE)

        val saveLogin = prefs.getString("logi", "")
        val savePassword = prefs.getString("passw", "")


        startBtn.setOnClickListener{
            var login = loginEdit.text.toString()
            var password = loginEdit.text.toString()

                if (!login.isNullOrEmpty() && !password.isNullOrEmpty()){
                    prefs.edit().putString("logi", "ects").putString("passw", "ects2026").apply()

                    val newFragment = MainFragment()
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, newFragment)
                        .commit()
                }
                else {

                        AlertDialog.Builder(requireContext())
                            .setMessage("Введите логин и пароль")
                            .setPositiveButton("Ок", null)
                            .show()
                    }
                }

        return view
    }

}