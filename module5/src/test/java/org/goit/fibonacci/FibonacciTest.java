package org.goit.fibonacci;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FibonacciTest {

    private Fibonacci fibonacci;

    @BeforeEach
    void init() {
        fibonacci = new Fibonacci();
    }

    @Test
    void recursiveTest() {
        assertEquals(8, fibonacci.recursive(6));
    }

    @Test
    void dymanicProgrammingTest() {
        assertEquals(8, fibonacci.dynamicProgramming(6));
    }

    @Test
    void iterativeTest() {
        assertEquals(8, fibonacci.iterative(6));
    }

    @Test
    void dymanicProgrammingOneTest() {
        assertEquals(1, fibonacci.dynamicProgramming(1));
    }


    @Test
    void iterativeOneTest() {
        assertEquals(1, fibonacci.iterative(1));
    }

    @Test
    void recursiveOneTest() {
        assertEquals(1, fibonacci.recursive(1));
    }
}
