fun main() {
    val task1 = Task(
        "Написать отчет",
        "Подготовить квартальный отчет",
        Priority.HIGH
    )

    val task2 = Task(
        "Написать отчет",
        "Подготовить квартальный отчет",
        Priority.HIGH
    )

    val task3 = Task(
        "Протестировать модуль",
        "Протестировать новый модуль оплаты",
        Priority.MEDIUM
    )

    println("task1 == task2: ${task1 == task2}") // true
    println("task1 == task3: ${task1 == task3}") // false

    println("hashCode task1: ${task1.hashCode()}")
    println("hashCode task2: ${task2.hashCode()}")
    println("hashCode task3: ${task3.hashCode()}")

    println("toString task1: $task1")
    println("toString task3: $task3")

    val task4 = task1.copy(priority = Priority.LOW)
    println("Копия task1 с LOW приоритетом: $task4")
    println("task1 == task4: ${task1 == task4}")

    val employee = Employee()
    employee.setFullName("Березкин Роман Александрович")
    employee.setPosition("Старший разработчик")
    employee.setSalary(120000)
    employee.setYearsOfExperience(8)

    val devDept = DevelopmentDepartment()
    val testDept = TestingDepartment()

    val reportGenerators: List<ReportGenerator> = listOf(
        employee,
        devDept,
        testDept
    )

    for (i in reportGenerators.indices) {
        println("Отчет #${i + 1}:")
        println(reportGenerators[i].generateReport())
        println()
    }
}