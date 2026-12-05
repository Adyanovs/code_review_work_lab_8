import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator = new Calculator();

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5,calculator.add(2,3));
        //TODO inser your realisation in test-method add
        Assertions.assertEquals(10, calculator.add(5,5));
    }

    @Test
    void dif() {
        assertEquals(5,calculator.dif(10,5));
        //TODO inser your realisation in test-method dif
        Assertions.assertEquals(3, calculator.dif(5,2));
    }

    @Test
    void div() {
        assertEquals(5,calculator.div(25,5));
        //TODO inser your realisation in test-method div
        Assertions.assertEquals(15, calculator.div(60,4));
    }

    @Test
    void times() {
        assertEquals(5,calculator.times(1,5));
        //TODO inser your realisation in test-method times
        Assertions.assertEquals(200, calculator.times(50, 4));
    }

    @Test
    void solver() {
        assertEquals(16,calculator.solver());
        //TODO inser your realisation in test-method solver
        Assertions.assertEquals(3, calculator.solver());
    }
}