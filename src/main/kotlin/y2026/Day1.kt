package y2026

object Day1 {
  fun partOne(lines: List<String>): Int = findCommonSupplies(lines)

  fun partTwo(lines: List<String>): Int = findCommonSupplies(lines, 1)

  private fun findCommonSupplies(lines: List<String>, sort: Int = -1): Int {
    val nums = lines.map(String::toInt).groupingBy { it }
    val counts = nums.eachCount().entries.sortedBy { sort * it.value }
    return counts.take(3).map { it.key }.reduce(Int::times)
  }
}
