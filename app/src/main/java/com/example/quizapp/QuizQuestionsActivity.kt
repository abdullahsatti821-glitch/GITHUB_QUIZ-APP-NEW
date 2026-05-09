package com.example.quizapp

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.View
import android.widget.*
import androidx.core.content.ContextCompat
import java.util.*
import kotlin.collections.ArrayList
import kotlin.reflect.typeOf

class QuizQuestionsActivity : AppCompatActivity() {
    private var userName: String? = null
    private var difficultyMode: String = "Easy"

    private var questionsList: ArrayList<Question> = ArrayList()
    private var currentQuestionIndex = 0
    private var selectedAlternativeIndex = -1
    private var totalScore = 0
    private val userAnswers = ArrayList<Int>()
    private val alternativesIds = arrayOf(R.id.optionOne, R.id.optionTwo, R.id.optionThree, R.id.optionFour)

    private var tvQuestion: TextView? = null
    private var ivImage: ImageView? = null
    private var progressBar: ProgressBar? = null
    private var tvProgress: TextView? = null
    private var btnSubmit: Button? = null
    private var tvAlternatives: ArrayList<TextView>? = null
    private var tvTimer: TextView? = null

    private var countDownTimer: CountDownTimer? = null
    private var timeLimit = 30000L // Default 30 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz_questions)

        userName = intent.getStringExtra(Constants.USER_NAME)
        difficultyMode = intent.getStringExtra(Constants.DIFFICULTY_MODE) ?: "Easy"

        questionsList = Constants.getQuestions(difficultyMode)
        
        if (difficultyMode == "Lightning") {
            timeLimit = 10000L // 10 seconds for Lightning mode
        }

        tvQuestion = findViewById(R.id.tvQuestion)
        ivImage = findViewById(R.id.ivImage)
        progressBar = findViewById(R.id.progressBar)
        tvProgress = findViewById(R.id.tvProgress)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvTimer = findViewById(R.id.tvTimer)
        tvAlternatives = arrayListOf(
            findViewById(R.id.optionOne),
            findViewById(R.id.optionTwo),
            findViewById(R.id.optionThree),
            findViewById(R.id.optionFour),
        )

        // Set progress bar max
        progressBar?.max = questionsList.size

        updateQuestion()

        btnSubmit?.setOnClickListener {
            if (selectedAlternativeIndex == -1) {
                Toast.makeText(this, "Please, select an alternative", Toast.LENGTH_SHORT).show()
            } else {
                userAnswers.add(selectedAlternativeIndex)
                val currentQuestion = questionsList[currentQuestionIndex]
                if (selectedAlternativeIndex == currentQuestion.correctAnswerIndex) {
                    totalScore++
                }

                if (currentQuestionIndex < questionsList.size - 1) {
                    currentQuestionIndex++
                    updateQuestion()
                } else {
                    navigateToResult()
                }
            }
        }

        tvAlternatives?.let {
            for (optionIndex in it.indices) {
                it[optionIndex].setOnClickListener {
                    selectedAlternativeView(it as TextView, optionIndex)
                }
            }
        }
    }

    private fun startTimer() {
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(timeLimit, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secondsRemaining = millisUntilFinished / 1000
                tvTimer?.text = String.format(Locale.getDefault(), "%02d:%02d", secondsRemaining / 60, secondsRemaining % 60)
            }

            override fun onFinish() {
                // When time is up, add -1 as answer if nothing selected
                userAnswers.add(selectedAlternativeIndex)
                
                if (currentQuestionIndex < questionsList.size - 1) {
                    currentQuestionIndex++
                    updateQuestion()
                } else {
                    navigateToResult()
                }
            }
        }.start()
    }

    private fun navigateToResult() {
        countDownTimer?.cancel()
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra(Constants.USER_NAME, userName)
        intent.putExtra(Constants.TOTAL_QUESTIONS, questionsList.size)
        intent.putExtra(Constants.SCORE, totalScore)
        intent.putIntegerArrayListExtra("USER_ANSWERS", userAnswers)
        startActivity(intent)
        finish()
    }

    private fun updateQuestion() {
        selectedAlternativeIndex = -1
        startTimer()

        val currentQuestion = questionsList[currentQuestionIndex]
        
        // Render Question Text
        tvQuestion?.text = currentQuestion.questionText
        
        // Handle image visibility (hide if 0)
        if (currentQuestion.image != 0) {
            ivImage?.setImageResource(currentQuestion.image)
            ivImage?.visibility = View.VISIBLE
        } else {
            ivImage?.visibility = View.GONE
        }
        
        // progressBar
        progressBar?.progress = currentQuestionIndex + 1
        // Text of progress bar
        tvProgress?.text = "${currentQuestionIndex + 1}/${questionsList.size}"

        for (alternativeIndex in currentQuestion.alternatives.indices) {
            tvAlternatives!![alternativeIndex].text = currentQuestion.alternatives[alternativeIndex]
            tvAlternatives!![alternativeIndex].alpha = 1.0f
        }

        btnSubmit?.text = if (currentQuestionIndex == questionsList.size - 1) "FINISH" else "NEXT"
    }

    private fun defaultAlternativesView() {
        for (alternativeTv in tvAlternatives!!) {
            alternativeTv.alpha = 0.6f
        }
    }

    private fun selectedAlternativeView(option: TextView, index: Int) {
        defaultAlternativesView()
        selectedAlternativeIndex = index
        option.alpha = 1.0f
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}