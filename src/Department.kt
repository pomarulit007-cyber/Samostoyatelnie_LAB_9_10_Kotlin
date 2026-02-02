abstract class Department : ReportGenerator {
    abstract val departmentName: String
    abstract fun printDepartmentGoal()
}

class DevelopmentDepartment : Department() {
    override val departmentName: String = "Разработка"

    override fun printDepartmentGoal() {
        println("Писать чистый код")
    }

    // Реализация интерфейса ReportGenerator
    override fun generateReport(): String {
        return "==================================\n" +
                "ОТЧЕТ ОТДЕЛА\n" +
                "==================================\n" +
                "Название:      $departmentName\n" +
                "Цель отдела:   Разработка программного обеспечения,\n" +
                "               создание новых функций и поддержка\n" +
                "               существующего кода.\n" +
                "=================================="
    }
}

class TestingDepartment : Department() {
    override val departmentName: String = "Тестирование"

    override fun printDepartmentGoal() {
        println("Находить все баги")
    }

    // Реализация интерфейса ReportGenerator
    override fun generateReport(): String {
        return "==================================\n" +
                "ОТЧЕТ ОТДЕЛА\n" +
                "==================================\n" +
                "Назнавание:      $departmentName\n" +
                "Цель отдела:   Тестирование программного обеспечения,\n" +
                "               поиск и документирование ошибок,\n" +
                "               обеспечение качества продукта.\n" +
                "=================================="
    }
}