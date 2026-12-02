package y2026

import kotlin.text.zipWithNext

object Day2 {
  val waypoints = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

  fun partOne(lines: List<String>): Int {
    return "r${lines.first()}".zipWithNext(::dist).sum()
  }

  fun partTwo(lines: List<String>): Int {
    val counts = lines.first().groupingBy { it }.eachCount()
    return findMax(counts)
  }

  private fun findMax(counts: Map<Char, Int>, current: Char = 'r'): Int {
    if (counts.isEmpty()) return 0

    return counts.map { next ->
      dist(current, next.key) + 6 * (next.value - 1) + findMax(counts.filterNot { next == it }, next.key)
    }.max()
  }

  private fun dist(current: Char, next: Char): Int =
    waypoints[next]?.let { (it - (waypoints[current] ?: 0) - 1).mod(waypoints.size) + 1 } ?: 0
}
