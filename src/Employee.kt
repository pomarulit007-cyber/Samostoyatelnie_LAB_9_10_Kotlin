class Employee {
    private var fullName: String = ""
    private var position: String = ""
    private var salary: Int = 0
    private var yearsOfExperience: Int = 0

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
}