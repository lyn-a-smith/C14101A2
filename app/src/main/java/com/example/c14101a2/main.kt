package com.example.c14101a2

fun main () {
    val schoolName = "SDGKU"
    var myAge = 20

    println(schoolName)
    println(myAge)

    myAge = 35
    println(myAge)

    // CHALLENGE 1 SESSION 2
    println("============================")
    println("======= CHALLENGE 1 ========")
    val country = "USA"
    var currentCourse = "101"

    println(country)
    println(currentCourse)

    val birthYear = 1991
    var favorieFood = "steak"

    println(birthYear)
    println(favorieFood)

    favorieFood = "fish"
    println(favorieFood)

    println("============================")
    println("======= DATA TYPES ========")
    // THIS IS A STRING
    val city = "San Diego"
    // THIS IS AN INT
    val steps = 3029
    // THIS IS A BOOLEAN
    val isVerified = true
    // THIS IS A FLOAT
    val productPrice = 19.99f
    // THIS IS A DOUBLE
    val rating = 4.8

    println(city)
    println(steps)
    println(isVerified)
    println(productPrice)
    println(rating)

    // THIS IS A LIST
    val groceries: List<String> = listOf("Milk", "Eggs", "Juice", "Apples")
    println(groceries)
    println(groceries[0])

    // CHALLENGE 2 SESSION 2
    println("============================")
    println("======= CHALLENGE 2 ========")

    val name = "Lyn"
    val cohort = 14
    val isStudent = true
    val height = 6.0
    val favMobileApps: List<String> = listOf("Clock", "LinkedIn", "YouTube")

    println(name)
    println(cohort)
    println(isStudent)
    println(height)
    println(favMobileApps)

    println("============================")
    println("======= STRING TEMPLATES ========")
    println("My name is $name")
    println("I'm $myAge years old")

    // CHALLENGE 3 SESSION 2
    println("============================")
    println("======= CHALLENGE 3 ========")
    val favoriteSport = "Baseball"
    val favoriteTeam = "Los Angeles Dodgers"
    val dreamStadium = "Dodger Stadium"
    val favoritePlayers: List<String> = listOf("Shohei Ohtani", "Mookie Betts", "Freddie Freeman")

    println("My favorite sport is $favoriteSport, and my favorite team is the $favoriteTeam.")
    println("I haven't been to a game yet, but I really want to visit $dreamStadium.")
    println("My top three players are ${favoritePlayers[0]}, ${favoritePlayers[1]}, and ${favoritePlayers[2]}.")

    println("============================")
    println("======= CONTROL STRUCTURES ========")
    // IF-ELSE STATEMENT
    println("IF-ELSE EXAMPLE")
    if (myAge >= 21) {
        println("Adult")
    } else {
        println("Minor")
    }

    // WHEN EXAMPLE
    println("WHEN EXAMPLE")
    val grade = "A"
    when (grade) {
        "A" -> println("Excellent")
        "B" -> println("Good")
        "C" -> println("Average")
        else -> println("Keep improving")
    }

    // FOR LOOP EXAMPLE
    println("FOR LOOP  EXAMPLE")
    for (i in 1..5) {
        println("Number: $i")
    }
    // LOOP THROUGH A LIST
    for (item in groceries) {
        println(item)
    }

    println("============================")
    println("======= CHALLENGE 4 ========")

    // 1. Check if number is positive or negative
    val numberToCheck = 14
    if (numberToCheck > 0) {
        println("$numberToCheck is positive")
    } else if (numberToCheck < 0) {
        println("$numberToCheck is negative")
    } else {
        println("$numberToCheck is zero")
    }

    // 2. Print numbers 1 to 10
    println("Printing numbers 1 to 10:")
    for (i in 1..10) {
        println(i)
    }

    // 3. Loop through a list of subjects and print them
    val subjects = listOf("Math", "Science", "History", "English")
    println("Printing subjects:")
    for (subject in subjects) {
        println(subject)
    }

    println("============================")
    println("======= CHALLENGE 5 ========")

    val gpa = 3.2

    // IF/ELSE for Pass/Fail
    if (gpa >= 2.0) {
        println("Pass")
    } else {
        println("Fail")
    }

    // WHEN statement for Letter Grade
    when {
        gpa >= 3.5 -> println("A")
        gpa >= 3.0 -> println("B")
        gpa >= 2.5 -> println("C")
        gpa >= 2.0 -> println("D")
        else -> println("F")
    }
}