package com.example.myapplication


val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>()

fun main() {
    println("=" .repeat(50))
    println("Welcome to Student Management System")
    println("=" .repeat(50))

    var running = true

    while (running) {
        displayMenu()
        print("\nEnter your choice: ")

        when (readLine()?.toIntOrNull()) {
            1 -> registerStudent()
            2 -> viewAllStudents()
            3 -> createCourse()
            4 -> viewAllCourses()
            5 -> enrollStudentInCourse()
            6 -> viewCourseStudents()
            7 -> {
                println("\n Thank you for using Student Management System!")
                running = false
            }
            else -> println("\n Invalid choice! Please enter a number between 1-7.")
        }

        if (running) {
            println("\nPress Enter to continue...")
            readLine()
        }
    }
}

/**
 * Displays the main menu options
 */
fun displayMenu() {
    println("\n${"=".repeat(50)}")
    println("MAIN MENU")
    println("=".repeat(50))
    println("1. Register New Student")
    println("2. View All Students")
    println("3. Create New Course")
    println("4. View All Courses")
    println("5. Enroll Student in Course")
    println("6. View Students in a Course")
    println("7. Exit")
    println("=".repeat(50))
}

/**
 * Registers a new student in the system
 */
fun registerStudent() {
    println("\n--- Register New Student ---")

    print("Enter Student ID (e.g., ST001): ")
    val id = readLine()?.trim() ?: ""

    if (id.isEmpty()) {
        println("Student ID cannot be empty!")
        return
    }

    if (students.any { it.id == id }) {
        println("Student ID already exists!")
        return
    }

    print("Enter Student Name: ")
    val name = readLine()?.trim() ?: ""

    if (name.isEmpty()) {
        println("Student name cannot be empty!")
        return
    }

    print("Enter Email (press Enter to skip): ")
    val emailInput = readLine()?.trim()
    val email = if (emailInput.isNullOrEmpty()) null else emailInput

    print("Enter Major: ")
    val major = readLine()?.trim() ?: ""

    if (major.isEmpty()) {
        println("Major cannot be empty!")
        return
    }

    val student = Student(id, name, email, major)
    students.add(student)

    println("\nStudent registered successfully!")
    println("   ID: ${student.id}")
    println("   Name: ${student.name}")
    println("   Email: ${student.email ?: "Not provided"}")
    println("   Major: ${student.major}")
}

/**
 * Displays all registered students
 */
fun viewAllStudents() {
    println("\n--- All Registered Students ---")

    if (students.isEmpty()) {
        println("No students registered yet.")
        return
    }

    println("\nTotal Students: ${students.size}")
    println("-".repeat(50))

    students.forEach { student ->
        println("ID: ${student.id}")
        println("Name: ${student.name}")
        println("Email: ${student.email ?: "Not provided"}")
        println("Major: ${student.major}")
        println("-".repeat(50))
    }
}

/**
 * Creates a new course in the system
 */
fun createCourse() {
    println("\n--- Create New Course ---")

    print("Enter Course ID (e.g., CS101): ")
    val courseId = readLine()?.trim() ?: ""

    if (courseId.isEmpty()) {
        println("Course ID cannot be empty!")
        return
    }

    if (courses.any { it.courseId == courseId }) {
        println("Course ID already exists!")
        return
    }

    print("Enter Course Name: ")
    val courseName = readLine()?.trim() ?: ""

    if (courseName.isEmpty()) {
        println("Course name cannot be empty!")
        return
    }

    print("Enter Credits: ")
    val credits = readLine()?.toIntOrNull()

    if (credits == null || credits <= 0) {
        println("Invalid credits! Please enter a positive number.")
        return
    }

    val course = Course(courseId, courseName, credits)
    courses.add(course)

    println("\nCourse created successfully!")
    println("   Course ID: ${course.courseId}")
    println("   Course Name: ${course.courseName}")
    println("   Credits: ${course.credits}")
}

/**
 * Displays all courses with enrollment numbers
 */
fun viewAllCourses() {
    println("\n--- All Available Courses ---")

    if (courses.isEmpty()) {
        println("No courses available yet.")
        return
    }

    println("\nTotal Courses: ${courses.size}")
    println("-".repeat(50))

    courses.forEach { course ->
        val enrollmentCount = enrollments.count { it.courseId == course.courseId }
        println("Course ID: ${course.courseId}")
        println("Course Name: ${course.courseName}")
        println("Credits: ${course.credits}")
        println("Enrolled Students: $enrollmentCount")
        println("-".repeat(50))
    }
}

/**
 * Enrolls a student in a course
 */
fun enrollStudentInCourse() {
    println("\n--- Enroll Student in Course ---")

    if (students.isEmpty()) {
        println("No students registered yet!")
        return
    }

    if (courses.isEmpty()) {
        println("No courses available yet!")
        return
    }

    print("Enter Student ID: ")
    val studentId = readLine()?.trim() ?: ""

    val student = students.find { it.id == studentId }
    if (student == null) {
        println("Student not found!")
        return
    }

    print("Enter Course ID: ")
    val courseId = readLine()?.trim() ?: ""

    val course = courses.find { it.courseId == courseId }
    if (course == null) {
        println("Course not found!")
        return
    }

    if (enrollments.any { it.studentId == studentId && it.courseId == courseId }) {
        println("Student is already enrolled in this course!")
        return
    }

    val enrollment = Enrollment(studentId, courseId)
    enrollments.add(enrollment)

    println("\nEnrollment successful!")
    println("   Student: ${student.name} (${student.id})")
    println("   Course: ${course.courseName} (${course.courseId})")
}

/**
 * Displays all students enrolled in a specific course
 */
fun viewCourseStudents() {
    println("\n--- View Students in a Course ---")

    if (courses.isEmpty()) {
        println("No courses available yet!")
        return
    }

    print("Enter Course ID: ")
    val courseId = readLine()?.trim() ?: ""

    val course = courses.find { it.courseId == courseId }
    if (course == null) {
        println("Course not found!")
        return
    }

    val courseEnrollments = enrollments.filter { it.courseId == courseId }

    println("\nCourse: ${course.courseName} (${course.courseId})")
    println("Credits: ${course.credits}")
    println("-".repeat(50))

    if (courseEnrollments.isEmpty()) {
        println("No students enrolled in this course yet.")
        return
    }

    println("Enrolled Students: ${courseEnrollments.size}")
    println("-".repeat(50))

    courseEnrollments.forEach { enrollment ->
        val student = students.find { it.id == enrollment.studentId }
        if (student != null) {
            println("ID: ${student.id}")
            println("Name: ${student.name}")
            println("Email: ${student.email ?: "Not provided"}")
            println("Major: ${student.major}")
            println("-".repeat(50))
        }
    }
}