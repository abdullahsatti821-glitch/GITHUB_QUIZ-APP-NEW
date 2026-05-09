package com.example.quizapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val btnStart = findViewById<Button>(R.id.btnStart)
        val rgDifficulty = findViewById<RadioGroup>(R.id.rgDifficulty)

        btnStart.setOnClickListener {
            if (etName.text.isEmpty()) {
                Toast.makeText(this, "Please, enter your name", Toast.LENGTH_LONG).show()
            } else {
                val selectedId = rgDifficulty.checkedRadioButtonId
                val rbSelected = findViewById<RadioButton>(selectedId)
                val mode = rbSelected.text.toString() // Now just "Easy", "Medium", or "Hard"

                val intent = Intent(this, QuizQuestionsActivity::class.java)
                intent.putExtra(Constants.USER_NAME, etName.text.toString())
                intent.putExtra(Constants.DIFFICULTY_MODE, mode)
                startActivity(intent)
            }
        }
    }
}