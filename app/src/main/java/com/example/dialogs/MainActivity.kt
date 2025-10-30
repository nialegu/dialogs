package com.example.dialogs

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var resultText: TextView
    private lateinit var showDialogButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultText = findViewById(R.id.resultText)
        showDialogButton = findViewById(R.id.showDialogButton)

        showDialogButton.setOnClickListener {
            showCustomDialog()
        }
    }

    private fun showCustomDialog() {
        val inputField = EditText(this)
        inputField.hint = getString(R.string.enter_text)

        val dialog = AlertDialog.Builder(this)
            .setTitle(getString(R.string.enter_text))
            .setView(inputField)
            .setCancelable(false)

            .setPositiveButton(getString(R.string.send)) { _, _ ->
                val text = inputField.text.toString()
                resultText.text = text
            }

            .setNegativeButton(getString(R.string.close)) { dialog, _ ->
                dialog.dismiss()
            }

            .setNeutralButton(getString(R.string.exit)) { _, _ ->
                finishAffinity()
            }
            .create()

        dialog.show()
    }
}