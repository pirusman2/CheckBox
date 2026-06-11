package com.example.checkbox

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var checkBoxKotlin: CheckBox
    private lateinit var checkBoxJava: CheckBox
    private lateinit var checkBoxPython: CheckBox

    private lateinit var textViewChoose: TextView

    private lateinit var showButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        checkBoxKotlin = findViewById(R.id.checkBoxKotlin)
        checkBoxJava = findViewById(R.id.checkBoxJava)
        checkBoxPython = findViewById(R.id.checkBoxPython)
        textViewChoose = findViewById(R.id.textView)
        showButton = findViewById(R.id.showButton)

        showButton.setOnClickListener {
            val sb = StringBuilder()
            sb.append(checkBoxKotlin.text.toString() + "Status is " +
                        checkBoxKotlin.isChecked + "\n")
            sb.append(checkBoxJava.text.toString() + "Status is " +
                       checkBoxJava.isChecked + "\n")
            sb.append(checkBoxPython.text.toString() + "Status is " +
                       checkBoxPython.isChecked + "\n")

            textViewChoose.text = sb.toString()
        }
    }
}