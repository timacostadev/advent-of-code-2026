package day02

import utils.readInput

fun main() {
    fun part1(input: List<String>): Int {
        val waypoints = "roygbv"
        var currentPos = 0
        var distance = 0

        for (color in input.first()) {
            val target = waypoints.indexOf(color)

            distance += if (target > currentPos) {
                target - currentPos
            } else {
                waypoints.length -currentPos + target
            }

            currentPos = target
        }

        return distance
    }

    fun part2(input: List<String>): Int {
        return -1
    }

    // Or read a large test input from the `src/day01/test.txt` file:
    val testInput = readInput("day02/test")
    check(part1(testInput) == 16)
    //check(part2(testInput) == 193050)

    // Read the input from the `src/day01/input.txt` file.
    val input = readInput("day02/input")
    check(part1(input) == 3701)
    //check(part2(input) == 445611491)
}
