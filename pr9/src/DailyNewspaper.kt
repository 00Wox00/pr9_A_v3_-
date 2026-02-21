class DailyNewspaper(
    name: String,
    number: Int,
    issueDate: String,
    val dailyEdition: Int  // дополнительное свойство
) : Newspaper(name, number, issueDate) {

    // Специальный метод для ежедневной газеты
    fun showDailyInfo() {
        showInfo()  // вызываем метод родителя
        println("Ежедневный выпуск №$dailyEdition")
    }

    // Дополнительная функция
    fun isMorningIssue(): Boolean {
        return dailyEdition % 2 == 0  // четные - утренние
    }
}
