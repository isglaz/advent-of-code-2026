package day01

import println
import inputAsInts

fun main() {
    fun inputToMap(input: List<Int>): MutableMap<Int, Int> {
        val counts = mutableMapOf<Int, Int>()

        for (num in input) {
            counts.merge(num, 1, Int::plus)
        }

        return counts
    }

    fun part1(input: List<Int>): Int {
        return inputToMap(input).entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1) { acc, e -> acc * e.key }
    }

    fun part2(input: List<Int>): Int {
        return inputToMap(input).entries
            .sortedBy { it.value }
            .take(3)
            .fold(1) { acc, e -> acc * e.key }
    }

    val input = inputAsInts("Day01")
    part1(input).println()
    part2(input).println()
}
