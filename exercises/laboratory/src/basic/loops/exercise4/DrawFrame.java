package basic.loops.exercise4;

import java.util.Scanner;

public class DrawFrame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int width, height;

        System.out.println("\nDraw a frame");

        System.out.print("Enter height: ");
        height = scanner.nextByte();

        System.out.print("Enter width: ");
        width = scanner.nextByte();

        for (int y = 0; y <= height - 1; y++) {
            for (int x = 0; x <= width - 1; x++) {
                if (y == 0) {
                    System.out.print("*");
                } else if (y > 0 && x == 0) {
                    System.out.print("*");
                } else if (y > 0 && x > 0 && x <= width - 2 && y < height - 1) {
                    System.out.print(" ");
                } else if (x == width - 1) {
                    System.out.print("*");
                } else if (y == height - 1) {
                    System.out.print("*");
                }
            }
            System.out.println();
       }
   }
}