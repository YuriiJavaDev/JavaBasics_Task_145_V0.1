package com.yurii.pavlenko;

/**
 * Validates whether a character is a numeric digit.
 */
public class Solution {
    public static void main(String[] args) {
        char ch = '7';

        // Perform the validation check
        boolean isDigit = Character.isDigit(ch);

        // Display the validation result
        System.out.println("Is the character a digit? " + isDigit);
    }
}