package com.example.quizapp

object Constants {
    val USER_NAME: String = "user_name"
    val TOTAL_QUESTIONS: String = "total_questions"
    val SCORE: String = "score"
    val DIFFICULTY_MODE: String = "difficulty_mode"

    fun getQuestions(mode: String = "Easy"): ArrayList<Question> {
        val questionsList = ArrayList<Question>()
        
        when (mode) {
            "Easy" -> {
                questionsList.add(Question(1, "What is the capital of Pakistan?", 0, arrayListOf("Islamabad", "Karachi", "Lahore", "Faisalabad"), 0))
                questionsList.add(Question(2, "Who is the founder of Pakistan?", 0, arrayListOf("Allama Iqbal", "Liaquat Ali Khan", "Quaid-e-Azam", "Sir Syed Ahmed"), 2))
                questionsList.add(Question(3, "Which is the national language of Pakistan?", 0, arrayListOf("Punjabi", "Sindhi", "Urdu", "Pashto"), 2))
                questionsList.add(Question(4, "What is the national sport of Pakistan?", 0, arrayListOf("Cricket", "Football", "Field Hockey", "Squash"), 2))
                questionsList.add(Question(5, "In which year did Pakistan gain independence?", 0, arrayListOf("1946", "1947", "1948", "1950"), 1))
                questionsList.add(Question(6, "Which is the largest city of Pakistan by population?", 0, arrayListOf("Karachi", "Lahore", "Islamabad", "Rawalpindi"), 0))
                questionsList.add(Question(7, "What is the national flower of Pakistan?", 0, arrayListOf("Rose", "Tulip", "Jasmine", "Sunflower"), 2))
                questionsList.add(Question(8, "Which mountain peak is the highest in Pakistan?", 0, arrayListOf("Nanga Parbat", "K2", "Broad Peak", "Rakaposhi"), 1))
                questionsList.add(Question(9, "What is the national animal of Pakistan?", 0, arrayListOf("Markhor", "Lion", "Tiger", "Snow Leopard"), 0))
                questionsList.add(Question(10, "How many provinces are there in Pakistan?", 0, arrayListOf("3", "4", "5", "6"), 1))
            }
            "Medium" -> {
                questionsList.add(Question(1, "Which is the longest river in Pakistan?", 0, arrayListOf("Jhelum", "Chenab", "Indus", "Ravi"), 2))
                questionsList.add(Question(2, "Who was the first Prime Minister of Pakistan?", 0, arrayListOf("Quaid-e-Azam", "Liaquat Ali Khan", "Ayub Khan", "Zulfiqar Ali Bhutto"), 1))
                questionsList.add(Question(3, "What is the national fruit of Pakistan in summer?", 0, arrayListOf("Apple", "Mango", "Banana", "Guava"), 1))
                questionsList.add(Question(4, "The Badshahi Mosque is located in which city?", 0, arrayListOf("Multan", "Lahore", "Peshawar", "Quetta"), 1))
                questionsList.add(Question(5, "Which is the smallest province of Pakistan by area?", 0, arrayListOf("Punjab", "Sindh", "KPK", "ICT"), 2))
                questionsList.add(Question(6, "What is the name of the border between Pakistan and Afghanistan?", 0, arrayListOf("Line of Control", "Durand Line", "Radcliffe Line", "Wagah"), 1))
                questionsList.add(Question(7, "Who is known as the 'Poet of the East'?", 0, arrayListOf("Faiz Ahmed Faiz", "Allama Iqbal", "Mirza Ghalib", "Habib Jalib"), 1))
                questionsList.add(Question(8, "Which is the national bird of Pakistan?", 0, arrayListOf("Peacock", "Parrot", "Chakor", "Eagle"), 2))
                questionsList.add(Question(9, "The Faisal Mosque is in which city?", 0, arrayListOf("Islamabad", "Karachi", "Lahore", "Sialkot"), 0))
                questionsList.add(Question(10, "Which desert is located in Sindh province?", 0, arrayListOf("Thal", "Cholistan", "Thar", "Kharan"), 2))
            }
            "Hard" -> {
                questionsList.add(Question(1, "When was the first constitution of Pakistan enforced?", 0, arrayListOf("1947", "1956", "1962", "1973"), 1))
                questionsList.add(Question(2, "Which city is known as the 'Manchester of Pakistan'?", 0, arrayListOf("Sialkot", "Faisalabad", "Gujranwala", "Hyderabad"), 1))
                questionsList.add(Question(3, "What was the old name of Bin Qasim Port?", 0, arrayListOf("Pipri", "Keti Bandar", "Gaddani", "Ormara"), 0))
                questionsList.add(Question(4, "Who was the first woman Prime Minister of Pakistan?", 0, arrayListOf("Fatima Jinnah", "Benazir Bhutto", "Hina Rabbani Khar", "Sherry Rehman"), 1))
                questionsList.add(Question(5, "Which is the largest lake in Pakistan?", 0, arrayListOf("Saiful Muluk", "Manchar", "Attabad", "Kachura"), 1))
                questionsList.add(Question(6, "The salt mine 'Khewra' is located in which district?", 0, arrayListOf("Chakwal", "Jhelum", "Khushab", "Mianwali"), 1))
                questionsList.add(Question(7, "Who was the first Governor General of Pakistan?", 0, arrayListOf("Liaquat Ali Khan", "Quaid-e-Azam", "Lord Mountbatten", "Khawaja Nazimuddin"), 1))
                questionsList.add(Question(8, "What is the meaning of the word 'Pakistan'?", 0, arrayListOf("Land of Peace", "Land of Purity", "Land of Beauty", "Land of Braves"), 1))
                questionsList.add(Question(9, "In which year did Pakistan become a nuclear power?", 0, arrayListOf("1995", "1997", "1998", "2000"), 2))
                questionsList.add(Question(10, "Which is the second largest city of Pakistan?", 0, arrayListOf("Faisalabad", "Rawalpindi", "Lahore", "Multan"), 2))
            }
        }
        return questionsList
    }
}