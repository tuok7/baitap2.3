/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tucon
 */
import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Nhập mảng
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // Xử lý
        int tong = 0;
        int max = arr[0];
        int demAm = 0;

        System.out.print("Mảng vừa nhập: ");
        for (int x : arr) {
            System.out.print(x + " ");
            tong += x;
            if (x > max) max = x;
            if (x < 0) demAm++;
        }

        System.out.println("\nTổng các phần tử: " + tong);
        System.out.println("Số lớn nhất: " + max);
        System.out.println("Số lượng số âm: " + demAm);
    }
}