package y2026

import io.Filer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day2Tests {
  @Test
  fun partOneExample() {
    assertThat(Day2.partOne(listOf("obbvb"))).isEqualTo(16)
  }

  @Test
  fun partOne() {
    assertThat(Day2.partOne(Filer.readProblem(2026, 2))).isEqualTo(3505)
  }

  @Test
  fun partTwoExample() {
    assertThat(Day2.partTwo(listOf("rybryb"))).isEqualTo(32)
    assertThat(Day2.partTwo(listOf("vrvbvg"))).isEqualTo(33)
    assertThat(Day2.partTwo(listOf("groovyyoyo"))).isEqualTo(55)
    assertThat(Day2.partTwo(listOf("roygbvroygbvroygbv"))).isEqualTo(103)
  }

  @Test
  fun partTwo() {
    assertThat(Day2.partTwo(Filer.readProblem(2026, 2))).isEqualTo(5869)
  }
}
