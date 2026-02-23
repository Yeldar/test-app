package com.epam.nuralin.yeldar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeapYearCalculatorTest {

    @Test
    void isLeapYear() {
        LeapYearCalculator calculator = new LeapYearCalculator();
        assertFalse(calculator.isLeapYear(1900), "Leap year should be false for 1900");
        assertTrue(calculator.isLeapYear(2000), "Leap year should be false for 2000");
        assertFalse(calculator.isLeapYear(2001), "Leap year should be false for 2001");
        assertFalse(calculator.isLeapYear(2002), "Leap year should be false for 2002");
        assertFalse(calculator.isLeapYear(2003), "Leap year should be false for 2003");
        assertTrue(calculator.isLeapYear(2004), "Leap year should be false for 2004");
    }

}