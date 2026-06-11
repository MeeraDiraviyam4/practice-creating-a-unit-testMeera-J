import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    /*
     Checklist:
     ✓ The test class mirrors the name of the class being tested (CalculatorTest)
     ✓ The test method name clearly describes what is being tested
     ✓ The tests run independently and doesn't rely on other tests
     ✓ There is at least one happy path test
     ✓ There is at least one edge case test
     ✓ Appropriate assertions are used
     */

    @Test
    public void multiplyReturnsCorrectSumForPositiveNumbers() {

        int result = Calculator.multiply(10, 5);

        assertEquals(50, result);
    }

    @Test
    public void multiplyReturnsSameNumberWhenAddingZero() {

        int result = Calculator.multiply(5, 0);

        assertEquals(0, result);
    }
}