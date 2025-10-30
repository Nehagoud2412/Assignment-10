package com.codegnan.assignment10;

import java.util.Scanner;

public class ReadPrint2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read dimensions
        System.out.println("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.println("Enter number of columns: ");
        int cols = sc.nextInt();

        // Declare the 2D array
        int[][] array = new int[rows][cols];

        // Read the array values row-wise
        System.out.println("Enter array elements row-wise:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = sc.nextInt();
            }
        }

        // Print the array in matrix form
        System.out.println("The 2D array is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.println(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
