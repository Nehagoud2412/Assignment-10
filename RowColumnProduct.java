package com.codegnan.assignment10;

import java.util.*;

public class RowColumnProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input dimensions
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] array = new int[rows][cols];

        // Input elements
        System.out.println("Enter array elements row-wise:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                array[i][j] = sc.nextInt();

        // Calculate product row-wise
        System.out.println("Row-wise product:");
        for (int i = 0; i < rows; i++) {
            int rowProduct = 1;
            for (int j = 0; j < cols; j++) {
                rowProduct *= array[i][j];
            }
            System.out.println("Product of row " + (i + 1) + ": " + rowProduct);
        }

        // Calculate product column-wise
        System.out.println("Column-wise product:");
        for (int j = 0; j < cols; j++) {
            int colProduct = 1;
            for (int i = 0; i < rows; i++) {
                colProduct *= array[i][j];
            }
            System.out.println("Product of column " + (j + 1) + ": " + colProduct);
        }
    }
}
