package com.schoolglass.app

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import android.app.PendingIntent
import android.content.Intent

class ScheduleWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id ->
            val day = ScheduleData.todayIndex()
            val lessons = ScheduleData.lessons[day]
            val views = RemoteViews(context.packageName, R.layout.widget_schedule)
            views.setTextViewText(R.id.day_title, "${ScheduleData.days[day].uppercase()} · 9И")
            views.setTextViewText(R.id.date_title, "SCHOOL GLASS")
            val shown = (0..2).mapNotNull { i -> lessons.getOrNull(i)?.let { "${i+1}  ${it.subject}${if (it.room.isNotBlank()) " · ${it.room}" else ""}" } }
            views.setTextViewText(R.id.lesson_one, shown.getOrElse(0) { "Сегодня уроков нет" })
            views.setTextViewText(R.id.lesson_two, shown.getOrElse(1) { "" })
            views.setTextViewText(R.id.lesson_three, shown.getOrElse(2) { "" })
            val intent = Intent(context, MainActivity::class.java)
            val pi = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            views.setOnClickPendingIntent(R.id.day_title, pi)
            views.setOnClickPendingIntent(R.id.lesson_one, pi)
            manager.updateAppWidget(id, views)
        }
    }
}
