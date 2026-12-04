package day01

import utils.println
import utils.readInput

fun main() {
    fun part1(input: List<String>): Int {
        val ocurrences = mutableMapOf<String, Int>()

        for (e in input) {
            ocurrences[e] = ocurrences.getOrDefault(e, 0) + 1
        }

        val mostCommonIds = ocurrences.entries
            .sortedByDescending {
                it.value
            }.take(3)

        return mostCommonIds.fold(1) { acc, entry ->
            acc * entry.key.toInt()
        }
    }

    fun part2(input: List<String>): Int {
        val ocurrences = mutableMapOf<String, Int>()

        for (e in input) {
            ocurrences[e] = ocurrences.getOrDefault(e, 0) + 1
        }

        val lessCommonIds = ocurrences.entries
            .sortedBy {
                it.value
            }.take(3)

        return lessCommonIds.fold(1) { acc, entry ->
            acc * entry.key.toInt()
        }
    }

    // Or read a large test input from the `src/day01/test.txt` file:
    val testInput = readInput("day01/test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/day01/input.txt` file.
    val input = readInput("day01/input")
    check(part1(input) == 138371296)
    check(part2(input) == 445611491)
}
