package com.example.socialsparks

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) //Links the kotlin file to the XML layout (UI)

        val textInput = findViewById<EditText>(R.id.textInputEditText)
        val sparkButton = findViewById<Button>(R.id.button)
        val resetButton = findViewById<Button>(R.id.button2)
        val resultText = findViewById<TextView>(R.id.resultText)

        sparkButton.setOnClickListener {  //When spark button is clicked, do what is inside the curly brackets

            Log.d("SocialSparks", "Spark button clicked")

            val text = textInput.text.toString().lowercase()

            if (text.isEmpty()){ //If the user typed nothing, it will show an error message

                Log.d("SocialSparks", "Empty input detected")

                Toast.makeText(this, //A pop-up message that appears briefly and disappears on its own
                    "Please enter a time of day to get a spark!",
                    Toast.LENGTH_LONG).show()

            } else if (text == "morning") {

                Log.d("SocialSparks", "Morning match found")

                resultText.text = "Send a 'Good morning' text to a family member "

            } else if (text == "mid-morning") {

                Log.d("SocialSparks", "Mid-morning match found")

                resultText.text = "Reach out to colleague with a quick thank you!"

            } else if (text == "afternoon") {

                Log.d("SocialSparks", "Afternoon match found")

                resultText.text = "Share a funny meme or interesting link with a friend!"

            } else if (text == "snack") {

                Log.d("SocialSparks", "Snack match found")

                resultText.text = "Send a quick thinking of you message!"

            } else if (text == "dinner") {

                Log.d("SocialSparks", "Dinner match found")

                resultText.text = "Call a friend or relative for a 5 minute catch up!"

            } else if (text == "night") {

                Log.d("SocialSparks", "Night match found")

                resultText.text = "Leave a thoughtful comment on a friends post!"

            } else {

                Log.d("SocialSparks", "Invalid input entered")

                Toast.makeText(this, //If the user enters an unrecognised input, display an error Toast message
                    "Invalid input. Try Morning, Afternoon, Dinner or Night!",
                    Toast.LENGTH_SHORT).show()

            }
        }
        resetButton.setOnClickListener { //When Reset button is clicked, clear input field and result text

            Log.d("SocialSparks", "Reset button clicked")

            textInput.setText("")

            resultText.text = ""
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}