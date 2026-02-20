package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private lateinit var tvHistory: TextView

    private var currentInput = ""
    private var operator = ""
    private var firstValue = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)
        tvHistory = findViewById(R.id.tvHistory)

        setNumberButtonListeners()
        setOperationButtonListeners()

        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { delete() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { appendDecimal() }
    }

    private fun setNumberButtonListeners() {
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener { view ->
                val button = view as Button
                appendNumber(button.text.toString())
            }
        }
    }

    private fun setOperationButtonListeners() {
        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { setOperation("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { setOperation("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { setOperation("/") }
        findViewById<Button>(R.id.btnRemainder).setOnClickListener { setOperation("%") }
    }

    private fun appendNumber(number: String) {
        if (currentInput.length < 15) {
            if (currentInput == "0" && number != ".") {
                currentInput = number
            } else {
                currentInput += number
            }
            tvDisplay.text = currentInput
        }
    }

    private fun appendDecimal() {
        if (currentInput.isEmpty()) {
            currentInput = "0."
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        tvDisplay.text = currentInput
    }

    private fun delete() {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            if (currentInput.isEmpty()) {
                tvDisplay.text = "0"
            } else {
                tvDisplay.text = currentInput
            }
        }
    }

    private fun setOperation(op: String) {
        if (currentInput.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                calculate()
            }
            firstValue = currentInput.toDouble()
            operator = op
            currentInput = ""
            tvHistory.text = "$firstValue $operator"
        }
    }

    private fun calculate() {
        if (currentInput.isNotEmpty() && operator.isNotEmpty()) {
            val secondValue = currentInput.toDouble()

            val result = when (operator) {
                "+" -> firstValue + secondValue
                "-" -> firstValue - secondValue
                "*" -> firstValue * secondValue
                "/" -> if (secondValue != 0.0) firstValue / secondValue else Double.NaN
                "%" -> if (secondValue != 0.0) firstValue % secondValue else Double.NaN
                else -> secondValue
            }

            if (result.isNaN()) {
                tvDisplay.text = "Error"
                currentInput = ""
                operator = ""
                firstValue = 0.0
            } else {
                val resultString = if (result % 1 == 0.0) {
                    result.toLong().toString()
                } else {
                    String.format("%.5f", result)
                }
                tvDisplay.text = resultString
                currentInput = resultString
                operator = ""
            }
            tvHistory.text = ""
        }
    }

    private fun clear() {
        currentInput = ""
        operator = ""
        firstValue = 0.0
        tvDisplay.text = "0"
        tvHistory.text = ""
    }
}
