import org.scalatest.funsuite.AnyFunSuite

class SimpleTest extends AnyFunSuite {

  test("a simple assertion should pass") {
    println("Running a simple test...")
    assert(1 + 1 == 2)
  }

}