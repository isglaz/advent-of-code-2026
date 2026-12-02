package day02

import inputAsString
import println

fun main() {
    fun part1(input: String): Int {
        val waypoints = "roygbv"
        var currPos = 0
        var count = 0

        for (ch in input) {
            val nextPos = waypoints.indexOf(ch)

            var dist = (nextPos - currPos + waypoints.length) % waypoints.length
            if (dist == 0) dist = waypoints.length

            count += dist
            currPos = nextPos
        }

        return count
    }

    fun distance(from: Waypoint, to: Waypoint): Int {
        val d = (to.value - from.value).mod(6)
        return if (d == 0) 6 else d
    }

    fun part2(input: String): Int {
        val counts = input.map { Waypoint.fromColor(it) }
            .groupingBy { it }
            .eachCount()
            .toMutableMap()

        var current = Waypoint.R   // робот стартует на красной точке
        var total = 0

        while (counts.isNotEmpty()) {
            val next = counts.keys.maxBy { distance(current, it) }
            total += distance(current, next)

            val left = counts.getValue(next) - 1
            if (left == 0) counts.remove(next) else counts[next] = left

            current = next
        }
        return total
    }

    val input = inputAsString("Day02")
    part1(input).println()
    part2(input).println()
}

enum class Waypoint(val color: Char, val value: Int) {
    R('r', 6),
    V('v', 5),
    B('b', 4),
    G('g', 3),
    Y('y', 2),
    O('o', 1);

    companion object {
        private val byColor = entries.associateBy { it.color }

        fun fromColor(color: Char): Waypoint = byColor[color]!!
    }
}
