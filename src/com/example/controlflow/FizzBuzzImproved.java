package com.example.controlflow;
import java.util.Scanner;

public class FizzBuzzImproved {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hasta qué número quieres FizzBuzz? ");
        int max = sc.nextInt();
        int countFizz = 0, countBuzz = 0, countFB = 0;
        for (int i = 1; i <= max; i++) {
            boolean f = (i % 3 == 0);
            boolean b = (i % 5 == 0);
            if (f && b) {
                System.out.println("FizzBuzz");
                countFB++;
            } else if (f) {
                System.out.println("Fizz");
                countFizz++;
            } else if (b) {
                System.out.println("Buzz");
                countBuzz++;
            } else {
                System.out.println(i);
            }
        }
        System.out.printf("Resumen: Fizz=%d, Buzz=%d, FizzBuzz=%d%n", countFizz, countBuzz, countFB);
        sc.close();
    }
}

