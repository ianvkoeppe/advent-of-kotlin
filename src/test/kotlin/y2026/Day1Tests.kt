package y2026

import io.Filer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day1Tests {
  @Test
  fun partOneExample() {
    assertThat(Day1.partOne(Filer.readExample(2026, 1))).isEqualTo(186276)
  }

  @Test
  fun partOne() {
    assertThat(Day1.partOne(Filer.readProblem(2026, 1))).isEqualTo(20065374)
  }

  @Test
  fun partTwoExample() {
    assertThat(Day1.partTwo(Filer.readExample(2026, 1))).isEqualTo(193050)
  }

  @Test
  fun partTwo() {
    assertThat(Day1.partTwo(Filer.readProblem(2026, 1))).isEqualTo(226130328)
  }
}
