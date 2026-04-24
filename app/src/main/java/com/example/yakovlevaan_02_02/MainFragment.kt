package com.example.yakovlevaan_02_02

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner

class MainFragment : Fragment() {

    private lateinit var numEdit : EditText
    private lateinit var fromSpinner : Spinner
    private lateinit var toSpinner : Spinner
    private lateinit var countBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_main, container, false)

        numEdit = view.findViewById(R.id.num)
        fromSpinner = view.findViewById(R.id.from)
        toSpinner = view.findViewById(R.id.to)
        countBtn = view.findViewById(R.id.count_btn)

        val array = arrayOf("байт", "килобайт", "мегабайт", "гигабайт")

        val adapter = ArrayAdapter(requireContext(), com.google.android.material.R.layout.support_simple_spinner_dropdown_item, array)
        fromSpinner.adapter = adapter
        toSpinner.adapter = adapter

        countBtn.setOnClickListener{

            if (!numEdit.text.toString().isNullOrEmpty()) {
                val newFragment = ResultFragment()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, newFragment)
                    .commit()
            }
            else{
                AlertDialog.Builder(requireContext())
                    .setMessage("Введите данные")
                    .setPositiveButton("Ок", null)
                    .show()
            }
        }

        return view
    }

}