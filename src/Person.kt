open class Person(var name: String, var address: String) {
    open fun formatToString(): String {
        return "$name($address)"
    }
}

class Student(
    name: String, address: String
) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> =mutableListOf()
    val grades: MutableList<Int> =mutableListOf()
    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        println("Grade: $grades")
    }

    fun getAverageGrades(): Double {
        if (courses.isEmpty()) return 0.0
        var sum = 0.0
        val lengthOfGrade = grades.size
        for (grade in grades) {
            sum += grade
        }
        return sum / lengthOfGrade
    }

    override fun formatToString(): String {
        return "Student: ${super.formatToString()}"
    }
}

class Teacher(

    name: String,
    address: String
) : Person(name, address) {
    var numCourses: Int=0
    var courses: MutableList<String> =mutableListOf()
    fun addCourse(course: String): Boolean {
        if (course in courses) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (course !in courses) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }

    override fun formatToString(): String {
        return "Teacher: ${super.formatToString()}"
    }
}