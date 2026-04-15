package za.ac.iie.topsoccerteam

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Arrays

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val teams=arrayOf<String>("Mamelodi Sundowns FC",
                "Bidbvest Wits",
                "Orlando Pirates",
                "Kaizer Chiefs",
                "Cape Town City FC")

        val teamTV = findViewById<TextView>(R.id.teamTextView)
        //setting the TextView text to first Team
        teamTV.text=teams[0]
        // adding value teams[0]
        teams[0] = "Mamelodi Sundowns FC <3 "
        teamTV.text= Arrays.toString(teams)

        var teamsDisplay= ""
        teamsDisplay += "${teams[0]}\n"
        teamsDisplay += "${teams[1]}\n"
        teamsDisplay += "${teams[2]}\n"
        teamsDisplay += "${teams[3]}\n"
        teamsDisplay += "${teams[4]}\n"

        teamTV.text = teamsDisplay

        var counter = 0
        while (counter < teams.count() ){
            teamsDisplay += "${teams[counter]}\n"
            counter++
        }






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}