package com.epam.nuralin.yeldar;

import org.junit.jupiter.api.Test;

import static com.epam.nuralin.yeldar.FizzBuzz.RESPONSE_BUZZ;
import static com.epam.nuralin.yeldar.FizzBuzz.RESPONSE_FIZZ;
import static com.epam.nuralin.yeldar.FizzBuzz.RESPONSE_FIZZ_BUZZ;
import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    @Test
    void testFizz() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertEquals(RESPONSE_FIZZ, fizzBuzz.calculateFizzBuzz(3), "Checking value 3");
        assertEquals(RESPONSE_FIZZ, fizzBuzz.calculateFizzBuzz(9), "Checking value 9");
        assertEquals(RESPONSE_FIZZ, fizzBuzz.calculateFizzBuzz(-3), "Checking value -3");
    }

    @Test
    void testBuzz() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertEquals(RESPONSE_BUZZ, fizzBuzz.calculateFizzBuzz(5), "Checking value 5");
        assertEquals(RESPONSE_BUZZ, fizzBuzz.calculateFizzBuzz(10), "Checking value 10");
        assertEquals(RESPONSE_BUZZ, fizzBuzz.calculateFizzBuzz(-5), "Checking value -5");
    }

    @Test
    void testFizzBuzz() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertEquals(RESPONSE_FIZZ_BUZZ,  fizzBuzz.calculateFizzBuzz(0), "Checking value 0");
        assertEquals(RESPONSE_FIZZ_BUZZ,  fizzBuzz.calculateFizzBuzz(15), "Checking value 15");
        assertEquals(RESPONSE_FIZZ_BUZZ,  fizzBuzz.calculateFizzBuzz(150), "Checking value 150");
        assertEquals(RESPONSE_FIZZ_BUZZ,  fizzBuzz.calculateFizzBuzz(-150), "Checking value -150");
    }

    @Test
    void testOther() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertEquals("2",  fizzBuzz.calculateFizzBuzz(2), "Checking value 2");
        assertEquals("11",  fizzBuzz.calculateFizzBuzz(11), "Checking value 11");
        assertEquals("-11",  fizzBuzz.calculateFizzBuzz(-11), "Checking value -11");
    }
}