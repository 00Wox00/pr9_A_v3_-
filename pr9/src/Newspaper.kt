open class Newspaper(
    var name: String,
    var number: Int,
    var issueDate: String
) {
    open fun showInfo() {
        println("Название: $name")
        println("Номер: $number")
        println("Дата выпуска: $issueDate")
    }
}
