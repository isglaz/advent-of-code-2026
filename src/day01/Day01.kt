package day01

import println
import readInput

fun main() {
    fun inputToMap(input: List<String>): MutableMap<Int, Int> {
        val counts = mutableMapOf<Int, Int>()

        for (line in input) {
            counts.merge(line.toInt(), 1, Int::plus)
        }

        return counts
    }

    fun part1(input: List<String>): Int {
        return inputToMap(input).entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1) { acc, e -> acc * e.key }
    }

    fun part2(input: List<String>): Int {
        return inputToMap(input).entries
            .sortedBy { it.value }
            .take(3)
            .fold(1) { acc, e -> acc * e.key }
    }

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
