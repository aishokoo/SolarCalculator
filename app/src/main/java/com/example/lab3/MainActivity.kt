package com.example.solarcalculator

import android.os.Bundle
import com.example.lab3.R
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var pcInput: EditText
    private lateinit var sigma1Input: EditText
    private lateinit var sigma2Input: EditText
    private lateinit var bInput: EditText
    private lateinit var saveButton: Button
    private lateinit var clearButton: Button
    private lateinit var outputText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        pcInput = findViewById(R.id.pcInput)
        sigma1Input = findViewById(R.id.sigma1Input)
        sigma2Input = findViewById(R.id.sigma2Input)
        bInput = findViewById(R.id.bInput)
        saveButton = findViewById(R.id.saveButton)
        clearButton = findViewById(R.id.clearButton)
        outputText = findViewById(R.id.outputText)
    }

    private fun setupClickListeners() {
        saveButton.setOnClickListener {
            calculateAndDisplayResults()
        }

        clearButton.setOnClickListener {
            clearInputs()
        }
    }

    private fun calculateAndDisplayResults() {
        if (!validateInputs()) {
            outputText.text = "Будь ласка, заповніть всі поля коректними числами"
            return
        }

        val pc = pcInput.text.toString().toDouble()
        val sigma1 = sigma1Input.text.toString().toDouble()
        val sigma2 = sigma2Input.text.toString().toDouble()
        val b = bInput.text.toString().toDouble()

        val results = SolarCalculator.calculateResults(pc, sigma1, sigma2, b)
        val formattedOutput = SolarCalculator.formatResults(results)

        outputText.text = formattedOutput
    }

    private fun validateInputs(): Boolean {
        return try {
            pcInput.text.toString().toDouble()
            sigma1Input.text.toString().toDouble()
            sigma2Input.text.toString().toDouble()
            bInput.text.toString().toDouble()
            true
        } catch (e: NumberFormatException) {
            false
        }
    }

    private fun clearInputs() {
        pcInput.text.clear()
        sigma1Input.text.clear()
        sigma2Input.text.clear()
        bInput.text.clear()
        outputText.text = ""
    }
}