package com.epam.nuralin.yeldar;

public class LeapYearCalculator {

    boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
