package com.example.controlflow;
import java.util.Scanner;

public class CombinedExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un número positivo: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i; // suma pares
            } else {
                sum -= i; // resta impares
            }
        }
        System.out.println("Resultado (sum pares - sum impares): " + sum);
        sc.close();
    }
}

