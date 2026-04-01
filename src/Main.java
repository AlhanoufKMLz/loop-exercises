//AlhanoufAllazzam

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

//        1.Write a program that prints the numbers from 1 to 100 such that:
//        If the number is a multiple of 3, you need to print "Fizz" instead of that
//        number.
//        If the number is a multiple of 5, you need to print "Buzz" instead of that
//        number.
//        If the number is a multiple of both 3 and 5, you need to print "FizzBuzz"
//        instead of that number.
        System.out.println("EXERCISE 1");
        for(int i = 1; i <= 100; i++){
            if(i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            } else if(i % 3 == 0){
                System.out.println("Fizz");
            } else if(i % 5 == 0){
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }


//        2.Write a Java program to reverse a string.
//        Test Data: Input a string: The quick brown fox Expected Output: Reverse
//        string: xof nworb kciuq ehT
        System.out.println("\nEXERCISE 2");
        System.out.print("Please enter string: ");
        String userString = input.nextLine();

        String reversed = "";

        for(int i = userString.length()-1; i >= 0 ; i--){
            reversed += userString.charAt(i);
        }

        System.out.println("Reverse string: " + reversed);


//        3.Write a program to find the factorial value of any number entered
//        through the keyboard.
        System.out.println("\nEXERCISE 3");
        System.out.print("Please enter number: ");
        int number = input.nextInt();

        if(number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            int factorial = 1;
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }
            System.out.println("Factorial of (" + number + "): " + factorial);
        }


//        4.Two numbers are entered through the keyboard. Write a program to find
//        the value of one number raised to the power of another. (Do not use Java
//        built-in method)
        System.out.println("\nEXERCISE 4");
        System.out.print("Please enter number: ");
        int num = input.nextInt();
        System.out.print("Please enter power: ");
        int counter, exponent;
        exponent = counter = input.nextInt();

        if (exponent < 0) {
            System.out.println("Negative powers are not supported.");
        } else {
            int result = 1;
            while (counter > 0){
                result *= num;
                counter--;
            }
            System.out.println(num + " ^ " + exponent + " = " + result);
        }


//        5.Write a program that reads a set of integers, and then prints the sum of
//        the even and odd integers.
        System.out.println("\nEXERCISE 5");
        System.out.print("Please enter start number: ");
        int startNumber = input.nextInt();
        System.out.print("Please enter end number: ");
        int endNumber = input.nextInt();

        int totalOdd = 0;
        int totalEven = 0;

        for(int i = startNumber; i <= endNumber; i++){
            if(i % 2 != 0) {
                totalOdd += i;
            } else {
                totalEven += i;
            }
        }
        System.out.println("Sum of ODD numbers from " + startNumber + " to " + endNumber + ": " + totalOdd);
        System.out.println("Sum of EVEN numbers from " + startNumber + " to " + endNumber + ": " + totalEven);


//        6.Write a program that prompts the user to input a positive integer. It
//        should then output a message indicating whether the number is a prime
//        number.
        System.out.println("\nEXERCISE 6");
        System.out.print("Please enter number: ");
        int num1 = input.nextInt();

        boolean isPrime = true;

        if(num1 <= 1){
            System.out.println("Number must be positive and greater than 1.");
            isPrime = false;
        } else {
            for(int i = 2; i <= Math.sqrt(num1); i++ ){
                if(num1 % i == 0){
                    isPrime = false;
                    break;
                }
            }
            System.out.println(num1 + (isPrime ? " is a prime number." : " is NOT a prime number."));
        }


//        7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
//        another for loop to print the days (Days 1 -7) for each week.
        System.out.println("\nEXERCISE 7");
        for(int i = 1; i <= 4; i++ ){
            System.out.println("Week " + i);
            for(int j = 1; j <= 7; j++){
                System.out.println("Day " + j);
            }
        }


//        8.Write a program thats check if the word is a palindrome or not. hint: A
//        string is said to be a palindrome if it is the same if we start reading it from
//        left to right or right to left.
        System.out.println("\nEXERCISE 8");
        System.out.print("Please enter word: ");
        input.nextLine();
        String word = input.nextLine().trim().toLowerCase();

        boolean isPalindrome = true;
        int startIndex = 0;
        int endIndex = word.length()-1;

        while(startIndex < endIndex){
            if(word.charAt(startIndex) != word.charAt(endIndex)){
                isPalindrome = false;
                break;
            }
            startIndex++;
            endIndex--;
        }

        System.out.println("Word \"" + word + "\" is " + (isPalindrome ? "" : "NOT " ) + "Palindrome.");
    }
}