package com.example.quizapp

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AnswersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_answers)

        val userAnswers = intent.getIntegerArrayListExtra("USER_ANSWERS")
        val questionsList = Constants.getQuestions()

        val rvAnswers: RecyclerView = findViewById(R.id.rvAnswers)
        rvAnswers.layoutManager = LinearLayoutManager(this)
        rvAnswers.adapter = AnswersAdapter(questionsList, userAnswers ?: arrayListOf())

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    private class AnswersAdapter(
        private val questions: ArrayList<Question>,
        private val userAnswers: ArrayList<Int>
    ) : RecyclerView.Adapter<AnswersAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvQuestion: TextView = view.findViewById(R.id.tvQuestion)
            val tvYourAnswer: TextView = view.findViewById(R.id.tvYourAnswer)
            val tvCorrectAnswer: TextView = view.findViewById(R.id.tvCorrectAnswer)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_answer_review, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val question = questions[position]
            val userAnswerIndex = if (position < userAnswers.size) userAnswers[position] else -1

            holder.tvQuestion.text = "${position + 1}. ${question.questionText}"
            
            val correctAnswer = question.alternatives[question.correctAnswerIndex]
            holder.tvCorrectAnswer.text = "Correct: $correctAnswer"

            if (userAnswerIndex == -1) {
                holder.tvYourAnswer.text = "Your Answer: Skipped/Timed out"
                holder.tvYourAnswer.setTextColor(Color.RED)
            } else {
                val userAnswer = question.alternatives[userAnswerIndex]
                holder.tvYourAnswer.text = "Your Answer: $userAnswer"
                if (userAnswerIndex == question.correctAnswerIndex) {
                    holder.tvYourAnswer.setTextColor(Color.parseColor("#4CAF50"))
                } else {
                    holder.tvYourAnswer.setTextColor(Color.RED)
                }
            }
        }

        override fun getItemCount(): Int = questions.size
    }
}