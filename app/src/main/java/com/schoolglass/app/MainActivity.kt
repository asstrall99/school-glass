package com.schoolglass.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private var selected = ScheduleData.todayIndex()
    private lateinit var content: LinearLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(20))
            setBackgroundColor(Color.rgb(23,23,25))
        }
        val title = TextView(this).apply {
            text = "SCHOOL GLASS\n9 И · РАСПИСАНИЕ"
            textSize = 25f; setTextColor(Color.WHITE); typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }
        root.addView(title)
        val sub = TextView(this).apply {
            text = "LIQUID GLASS  •  HONOR EDITION"
            textSize = 10f; setTextColor(Color.rgb(218,125,128)); setPadding(0,dp(8),0,dp(18))
        }
        root.addView(sub)
        val days = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        ScheduleData.days.forEachIndexed { index, day ->
            val b = Button(this).apply {
                text = day.take(2).uppercase()
                textSize = 11f
                setTextColor(Color.WHITE)
                setBackgroundTintList(android.content.res.ColorStateList.valueOf(if(index==selected) Color.rgb(165,61,66) else Color.rgb(55,55,59)))
                setOnClickListener { selected=index; renderLessons() }
            }
            days.addView(b, LinearLayout.LayoutParams(0, dp(46), 1f).apply { setMargins(dp(2),0,dp(2),0) })
        }
        root.addView(days)
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(0,dp(16),0,0) }
        root.addView(content, LinearLayout.LayoutParams(-1,0,1f))
        val foot = TextView(this).apply {
            text = "Нажми на день, чтобы посмотреть уроки"
            textSize=11f; setTextColor(Color.LTGRAY); gravity=Gravity.CENTER
        }
        root.addView(foot)
        setContentView(root)
        renderLessons()
    }
    private fun renderLessons() {
        content.removeAllViews()
        ScheduleData.lessons[selected].forEachIndexed { i, lesson ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(14),dp(11),dp(14),dp(11))
                background = android.graphics.drawable.GradientDrawable().apply {
                    cornerRadius=dp(16).toFloat()
                    setColor(Color.argb(110,255,255,255))
                    setStroke(dp(1), Color.argb(70,255,255,255))
                }
            }
            val number = TextView(this).apply { text="${i+1}"; textSize=16f; setTextColor(Color.rgb(229,116,120)); typeface=Typeface.DEFAULT_BOLD }
            val name = TextView(this).apply { text=lesson.subject; textSize=15f; setTextColor(Color.WHITE); setPadding(dp(14),0,0,0) }
            val room = TextView(this).apply { text=lesson.room; textSize=13f; setTextColor(Color.LTGRAY) }
            row.addView(number, LinearLayout.LayoutParams(dp(24),-2))
            row.addView(name, LinearLayout.LayoutParams(0,-2,1f))
            row.addView(room)
            content.addView(row, LinearLayout.LayoutParams(-1,-2).apply { bottomMargin=dp(8) })
        }
    }
    private fun dp(v:Int)= (v*resources.displayMetrics.density).toInt()
}
