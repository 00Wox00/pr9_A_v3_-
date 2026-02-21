class WeeklyNewspaper(
    name: String,
    number: Int,
    issueDate: String,
    val weekNumber: Int,
    val dayOfWeek: String
) : Newspaper(name, number, issueDate) {
    fun showWeeklyInfo() {
        showInfo()
        println("Неделя №$weekNumber")
        println("День выпуска: $dayOfWeek")
    }

    fun isWeekend(): Boolean {
        return dayOfWeek == "суббота" || dayOfWeek == "воскресенье"
    }
}
