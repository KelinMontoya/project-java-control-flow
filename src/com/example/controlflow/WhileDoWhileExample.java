package com.example.controlflow;
import java.util.Random;

public class WhileDoWhileExample {
    public static void main(String[] args) {
        Random r = new Random();
        int x = r.nextInt(10); // 0..9
        System.out.println("Generando hasta que salga 7 (while):");
        while (x != 7) {
            System.out.print(x + " ");
            x = r.nextInt(10);
        }
        System.out.println("\nSalió 7!");

        System.out.println("Do-while (contar 3 veces):");
        int c = 0;
        do {
            System.out.println("Iteración " + c);
            c++;
        } while (c < 3);
    }
}

