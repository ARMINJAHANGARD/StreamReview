package com.sadeghi;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        //q1
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("please enter the vowels");
//        String vowel = scanner.nextLine().toLowerCase();
//
//        boolean bool = false;
//        for (int i = 0; i < vowel.length(); i++) {
//            char ch = vowel.charAt(i);
//
//            if (ch == 'a' || ch == 'i' || ch == 'u' || ch == 'e' || ch == 'o') {
//                bool = true;
//                break;
//            }
//        }
//        if (bool) {
//            System.out.println(vowel + "  -.is vowel present");
//        } else {
//            System.out.println(vowel + "  -not present");
//        }


//        //q2
//
//
//        List<Integer> oddNumbers = Arrays.asList(1, 3, 5);
//        boolean result = oddNumbers.stream()
//                .allMatch(number -> number % 2 != 0);
//        System.out.println(result);
//
        //q3
//        String text = "Hello java ";
//        System.out.println(removeSpaces(text));

        //q5

//        int[] numbers = {10, 20, 30, 40, 40};
//        int firstLargest = numbers[0];
//        int secondLargest = numbers[0];
//
//        for (int i = 0; i < numbers.length; i++) {
//            if (numbers[i] > firstLargest) {
//                secondLargest = firstLargest;
//                firstLargest = numbers[i];
//            } else if (numbers[i] > secondLargest && numbers[i] < firstLargest) {
//                secondLargest = numbers[i];
//            }
//        }
//        System.out.println("second largest number:" + secondLargest);

        String s1 = "abc";
        String s2 = "abc";
        String s3 = new String("abc");
        System.out.println("s1 == s2 is:" + (s1 == s2));
        System.out.println("s1 == s3 is:" + (s1 == s3));
        System.out.println("s1 == s2 is:" + s1 .equals(s2));
        System.out.println("s1 == s3 is:" + s1 .equals(s3));

    }
    //q3.1
    // static String removeSpaces(String text) {
//        return text.chars()
//                .filter(character -> !Character.isWhitespace(character))
//                .collect(StringBuilder::new,
//                        StringBuilder::appendCodePoint,
//                        StringBuilder::append)
//                .toString();
    //q3.2
    // return text.replace(" ","");


    //  }


}