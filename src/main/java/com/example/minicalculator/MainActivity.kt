package com.example.minicalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var display: TextView

    var firstNumber = 0.0
    var operator = ""
    var newNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
    }

    fun numberClick(view: View) {

        val button = view as Button
        val number = button.text.toString()

        if (newNumber) {
            display.text = number
            newNumber = false
        } else {
            display.append(number)
        }
    }

    fun operatorClick(view: View) {

        val button = view as Button
        operator = button.text.toString()

        firstNumber = display.text.toString().toDouble()

        newNumber = true
    }

    fun calculate(view: View) {

        val secondNumber = display.text.toString().toDouble()

        val result = when (operator) {

            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "×" -> firstNumber * secondNumber
            "÷" -> firstNumber / secondNumber
            else -> secondNumber
        }

        display.text = result.toString()

        newNumber = true
    }

    fun clear(view: View) {

        display.text = "0"

        firstNumber = 0.0
        operator = ""
        newNumber = true
    }
}