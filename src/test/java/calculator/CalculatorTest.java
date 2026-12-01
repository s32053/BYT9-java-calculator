package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // TODO: write your tests here
    @Test
    void addReturnsSumOfTwoNegativeNumbers() {
        assertEquals(-5.0, calculator.add(-2.0, -3.0), DELTA);
    }

    @Test
    void addReturnsSumOfNegativeAndPositiveNumbers() {
        assertEquals(1.0, calculator.add(-2.0, 3.0), DELTA);
    }

    @Test
    void addReturnsSumOfPositiveAndNegativeNumbers() {
        assertEquals(-1.0, calculator.add(2.0, -3.0), DELTA);
    }

    @Test
    void addReturnsSumOfTwoDecimalNumbers() {
        assertEquals(5.954, calculator.add(2.12, 3.834), DELTA);
    }

    @Test
    void subtractReturnsDifferenceOfTwoPositiveNumbers() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
    }

    @Test
    void subtractReturnsDifferenceOfTwoNegativeNumbers() {
        assertEquals(-2.0, calculator.subtract(-5.0, -3.0), DELTA);
    }

    @Test
    void subtractReturnsNegativeDifferenceOfTwoPositiveNumbers() {
        assertEquals(-1.0, calculator.subtract(2.0, 3.0), DELTA);
    }

    @Test
    void subtractReturnsDifferenceOfTwoDecimalNumbers() {
        assertEquals(2.55, calculator.subtract(5.95, 3.4), DELTA);
    }

    @Test
    void multiplicationReturnsProductOfTwoPositiveNumbers() {
        assertEquals(15.0, calculator.multiply(5.0, 3.0), DELTA);
    }

    @Test
    void multiplicationReturnsProductOfTwoNegativeNumbers() {
        assertEquals(15.0, calculator.multiply(-5.0, -3.0), DELTA);
    }

    @Test
    void multiplicationReturnsNegativeProduct() {
        assertEquals(-15.0, calculator.multiply(-5.0, 3.0), DELTA);
    }

    @Test
    void multiplicationReturnsZero() {
        assertEquals(0.0, calculator.multiply(5.0, 0.0), DELTA);
    }

    @Test
    void multiplicationReturnsProductOfTwoDecimalNumbers() {
        assertEquals(18.986, calculator.multiply(5.5, 3.452), DELTA);
    }

    @Test
    void divisionReturnsQuotientOfTwoPositiveNumbers() {
        assertEquals(2.0, calculator.divide(6.0, 3.0), DELTA);
    }

    @Test
    void divisionReturnsQuotientOfTwoNegativeNumbers() {
        assertEquals(2.0, calculator.divide(-6.0, -3.0), DELTA);
    }

    @Test
    void divisionReturnsNegativeQuotient() {
        assertEquals(-2.0, calculator.divide(6.0, -3.0), DELTA);
    }

    @Test
    void divisionReturnsZero() {
        assertEquals(0.0, calculator.divide(0.0, 3.0), DELTA);
    }

    @Test
    void divisionDoesNotDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(6.0, 0.0));
    }

    @Test
    void divisionReturnsQuotientOfTwoDecimalNumbers() {
        assertEquals(0.5, calculator.divide(5.02, 10.04), DELTA);
    }

    @Test
    void powerReturnsPowerOfTwoPositiveNumbers() {
        assertEquals(8.0, calculator.power(2.0, 3), DELTA);
    }

    @Test
    void powerReturnsPowerOfTwoNegativeNumbers() {
        assertEquals(-0.125, calculator.power(-2.0, -3), DELTA);
    }

    @Test
    void powerReturnsPowerOfNegativeBase() {
        assertEquals(-8.0, calculator.power(-2.0, 3), DELTA);
    }

    @Test
    void powerReturnsPowerOfNegativeExponent() {
        assertEquals(0.125, calculator.power(2.0, -3), DELTA);
    }

    @Test
    void powerReturnsPowerOfDecimalBase() {
        assertEquals(20.25, calculator.power(4.5, 2), DELTA);
    }

    @Test
    void sqrtReturnsRootOfPositiveNumber() {
        assertEquals(2.0, calculator.sqrt(4.0), DELTA);
    }

    @Test
    void sqrtDoesNotReturnRootOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-2.0));
    }

    @Test
    void sqrtReturnsRootOfDecimalNumber() {
        assertEquals(0.5, calculator.sqrt(0.25), DELTA);
    }

    @Test
    void factorialReturnsFactorialOfPositiveNumber() {
        assertEquals(120, calculator.factorial(5), DELTA);
    }

    @Test
    void factorialReturnsFactorialOfZero() {
        assertEquals(1, calculator.factorial(0), DELTA);
    }

    @Test
    void factorialReturnsFactorialOfOne() {
        assertEquals(1, calculator.factorial(1), DELTA);
    }

    @Test
    void factorialDoesNotReturnFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-2));
    }

    @Test
    void factorialReturnsFactorialOfBigPositiveNumber() {
        assertEquals(479001600, calculator.factorial(12), DELTA);
    }

    @Test
    void factorialDoesNotReturnFactorialOfTooBigPositiveNumber() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(20));
    }
}
