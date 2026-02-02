class Employee : ReportGenerator {
    private var fullName: String = ""
    private var position: String = ""
    private var salary: Int = 0
    private var yearsOfExperience: Int = 0
    private var currentTask: Task? = null

    fun setFullName(name: String) {
        fullName = name
    }

    fun getFullName(): String {
        return fullName
    }

    fun setPosition(pos: String) {
        position = pos
    }

    fun getPosition(): String {
        return position
    }

    fun setSalary(value: Int) {
        if (value < 0) {
            println("Ошибка: зарплата не может быть отрицательной!")
        } else {
            salary = value
        }
    }

    fun getSalary(): Int {
        return salary
    }

    fun setYearsOfExperience(value: Int) {
        if (value > 50) {
            yearsOfExperience = 50
            println("Опыт ограничен 50 годами")
        } else if (value < 0) {
            println("Опыт не может быть отрицательным!")
        } else {
            yearsOfExperience = value
        }
    }

    fun getYearsOfExperience(): Int {
        return yearsOfExperience
    }

    fun assignTask(newTask: Task) {
        if (currentTask != null && !currentTask!!.isCompleted) {
            println("Сотрудник уже занят задачей '${currentTask!!.title}'")
        } else {
            currentTask = newTask
            println("Задача '${newTask.title}' назначена сотруднику $fullName")
        }
    }

    fun getCurrentTask(): Task? {
        return currentTask
    }

    override fun generateReport(): String {
        val taskInfo = currentTask?.let {
            "Текущая задача: ${it.title} (${it.priority})"
        } ?: "Текущая задача: нет"

        return "==================================\n" +
                "ОТЧЕТ О СОТРУДНИКЕ\n" +
                "==================================\n" +
                "ФИО:           $fullName\n" +
                "Должность:     $position\n" +
                "Зарплата:      $salary руб.\n" +
                "Опыт работы:   $yearsOfExperience лет\n" +
                "$taskInfo\n" +
                "=================================="
    }
}