package day03

import inputAsLines
import println

const val TREE = '#'

fun main() {
    fun findAllSquares1(
        v: Int,
        hor: Int,
        map: List<List<Char>>
    ): Int {
        var h = hor + 1
        var squaresFromThePoint = 0

        while (h < map[v].size) {
            if (map[v][h] == TREE) {
                val dist = h - hor

                if (v + dist < map[v].size && map[v + dist][hor] == TREE && map[v + dist][h] == TREE) {
                    squaresFromThePoint++
                }
            }

            h++
        }

        return squaresFromThePoint
    }

    fun part1(input: List<String>): Int {
        val map = input.map { it.toList() }
        var countSquares = 0

        for (i in map.indices) {
            for (j in map[i].indices) {
                if (map[i][j] == TREE) {
                    countSquares += findAllSquares1(i, j, map)
                }
            }
        }

        return countSquares
    }

    fun findAllSquares2(
        vert: Int,
        hor: Int,
        map: List<List<Char>>
    ): Int {
        var h = hor + 1
        var squaresFromThePoint = 0

        while (h < map[vert].size) {
            if (map[vert][h] == TREE) {
                val dist = h - hor

                if (vert + dist < map[vert].size && map[vert + dist][hor] == TREE && map[vert + dist][h] == TREE) {
                    squaresFromThePoint++
                }
            }

            var v = vert + 1
            while (v < map.size) {
                if (map[v][h] == TREE) {
                    val dH = h - hor
                    val dV = v - vert

                    if (vert + dH + dV < map.size && vert + dH < map[v].size && hor - dV >= 0 && hor - (dV - dH) >= 0
                        && map[vert + dH][hor - dV] == TREE && map[vert + dH + dV][hor - (dV - dH)] == TREE
                    ) {
                        squaresFromThePoint++
                    }
                }

                v++
            }

            h++
        }

        return squaresFromThePoint
    }

    fun part2(input: List<String>): Int {
        val map = input.map { it.toList() }
        var countSquares = 0

        for (i in map.indices) {
            for (j in map[i].indices) {
                if (map[i][j] == TREE) {
                    countSquares += findAllSquares2(i, j, map)
                }
            }
        }

        return countSquares
    }

    val input = inputAsLines("Day03")
    part1(input).println()
    part2(input).println()
}