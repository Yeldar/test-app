package com.epam.nuralin.yeldar;

public class FizzBuzz {

    public static final String RESPONSE_FIZZ = "Fizz";
    public static final String RESPONSE_BUZZ = "Buzz";
    public static final String RESPONSE_FIZZ_BUZZ = "FizzBuzz";

    public String calculateFizzBuzz(int number) {
        int mod3 = number % 3;
        int mod5 = number % 5;

        if (mod3 == 0 && mod5 == 0) {
            return RESPONSE_FIZZ_BUZZ;
        }
        if (mod3 == 0) {
            return RESPONSE_FIZZ;
        }
        if (mod5 == 0) {
            return RESPONSE_BUZZ;
        }
        return Integer.toString(number);
    }
}
