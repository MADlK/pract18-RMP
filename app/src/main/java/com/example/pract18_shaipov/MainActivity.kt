package com.example.pract18_shaipov

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import android.content.Context
import android.graphics.Color
import android.widget.LinearLayout
import androidx.core.content.ContextCompat


class MainActivity : AppCompatActivity() {
    fun Randomize(): Int{
        return (1..5).random()
    }


    private lateinit var but:androidx.appcompat.widget.AppCompatButton
    private lateinit var but2:androidx.appcompat.widget.AppCompatButton
    private lateinit var but3:androidx.appcompat.widget.AppCompatButton
    private lateinit var but4:androidx.appcompat.widget.AppCompatButton
    lateinit var snackbar: Snackbar
     var color: Int = Color.GREEN
    private var clickCount = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)



        val prefs = getSharedPreferences("prefs", Context.MODE_PRIVATE)
        clickCount = prefs.getInt("click_count", 0)

        but = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.but)
        but.setOnClickListener{
            clickCount++
            prefs.edit().putInt("click_count", clickCount).apply()
            snackbar = Snackbar.make(it, "нажатий: $clickCount", Snackbar.LENGTH_LONG)
            snackbar.setAction("и сюда тоже нажми") {

                Snackbar.make(it, "умничка, нажимай дальше)", Snackbar.LENGTH_SHORT).show()
            }
            snackbar.setActionTextColor(color)
            snackbar.show()
        }




        but2 = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.but2)
        but2.setOnClickListener{
            clickCount++
            prefs.edit().putInt("click_count", clickCount).apply()
            snackbar = Snackbar.make(it, "нажатий: $clickCount", Snackbar.LENGTH_LONG)
            snackbar.setAction("сбросить нажатия?") {
                clickCount = 0
                Snackbar.make(it, "сбросил", Snackbar.LENGTH_SHORT).show()
            }
            snackbar.setActionTextColor(color)
            snackbar.show()
        }




        but3 = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.but3)
        but3.setOnClickListener{
            clickCount++
            prefs.edit().putInt("click_count", clickCount).apply()
            snackbar = Snackbar.make(it, "нажатий: $clickCount", Snackbar.LENGTH_LONG)
            snackbar.setAction("изменить фон?") {
val layout = findViewById<LinearLayout>(R.id.main)
                layout.setBackgroundResource(R.drawable.kart)


            }
            snackbar.view.background = ContextCompat.getDrawable(this,R.drawable.radius)
            snackbar.setActionTextColor(color)
            snackbar.show()
        }




        but4 = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.but4)
        but4.setOnClickListener{
            clickCount++
            prefs.edit().putInt("click_count", clickCount).apply()
            snackbar = Snackbar.make(it, "нажатий: $clickCount", Snackbar.LENGTH_LONG)
            snackbar.setAction("изменить цвет всех на рандомный?") {
                var q = Randomize()
                color = when(q){
                    1 -> Color.YELLOW
                    2 -> Color.BLUE
                    3 -> Color.BLACK
                    4 -> Color.CYAN
                    5 -> Color.MAGENTA
                    else -> color
                }


            }
            snackbar.setActionTextColor(color)
            snackbar.show()
        }





    }
}




