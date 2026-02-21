fun main() {
    val newspapers = mutableListOf<Newspaper>()
    println("Сколько газет?")
    val count = readln().toInt()
    for (i in 1..count) {
        println("\nГазета $i")
        println("Тип газеты (1-обычная, 2-ежедневная, 3-еженедельная):")
        val type = readln().toInt()
        println("Название:")
        val name = readln()
        println("Номер:")
        val number = readln().toInt()
        println("Дата:")
        val date = readln()
        when (type) {
            2 -> {
                println("Номер ежедневного выпуска:")
                val ed = readln().toInt()
                newspapers.add(DailyNewspaper(name, number, date, ed))
            }

            3 -> {
                println("Номер недели:")
                val week = readln().toInt()
                println("День недели:")
                val day = readln()
                newspapers.add(WeeklyNewspaper(name, number, date, week, day))
            }

            else -> {
                newspapers.add(Newspaper(name, number, date))
            }
        }
    }

    println("\n=== ВСЕ ГАЗЕТЫ ===")
    for (g in newspapers) {
        when (g) {
            is DailyNewspaper -> {
                g.showDailyInfo()
            }

            is WeeklyNewspaper -> {
                g.showWeeklyInfo()
            }

            else -> {
                g.showInfo()
            }
        }
        println("---")
    }
}
