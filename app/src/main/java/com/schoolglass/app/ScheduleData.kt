package com.schoolglass.app

data class Lesson(val subject: String, val room: String = "")

object ScheduleData {
    val days = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница")
    val lessons = listOf(
        listOf(Lesson("Физ-ра"), Lesson("Математика","323"), Lesson("Искусство","240"), Lesson("Информатика","312*"), Lesson("Биология","427"), Lesson("Физика","241"), Lesson("Рус.лит.","237")),
        listOf(Lesson("Обществоведение","428"), Lesson("География","240"), Lesson("Англ.яз.","309"), Lesson("Бел.лит.","422"), Lesson("История","126"), Lesson("Математика","323"), Lesson("Химия","426")),
        listOf(Lesson("Физ-ра"), Lesson("Физика","300"), Lesson("Рус.лит.","237"), Lesson("Математика","323"), Lesson("Англ.яз.","309"), Lesson("История","126")),
        listOf(Lesson("Классный час","426"), Lesson("Рус.лит.","237"), Lesson("Рус.лит.","237"), Lesson("Труд"), Lesson("География","240"), Lesson("Математика","323"), Lesson("Бел.лит.","422")),
        listOf(Lesson("Англ.яз.","309"), Lesson("Химия","426"), Lesson("Физ-ра"), Lesson("Бел.лит.","422"), Lesson("История","126"), Lesson("Физика","330"))
    )
    // Android Calendar: Sunday=1, Monday=2 ... Saturday=7
    fun todayIndex(): Int = when (java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK)) {
        2 -> 0; 3 -> 1; 4 -> 2; 5 -> 3; 6 -> 4; else -> 0
    }
}
