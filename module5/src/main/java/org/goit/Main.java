package org.goit;

import org.goit.fibonacci.Fibonacci;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static Logger log = LoggerFactory.getLogger(Main.class);

    public static void main() {
        Fibonacci fibonacci = new Fibonacci();

        int number = 6;

        log.info("Current number = " + number);

        log.info("Iterative fibonacci: " + fibonacci.iterative(number));
        log.info("Recursive fibonacci: " + fibonacci.recursive(number));
        log.info("Dynamic programming fibonacci: " + fibonacci.dynamicProgramming(number));

    }
}
