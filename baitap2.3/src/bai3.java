/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tucon
 */
import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // Kiểm tra n > 0
        do {
            System.out.print("Nhập số nguyên dương n: ");
            n = sc.nextInt();
            if (n <= 0) System.out.println("Vui lòng nhập n > 0!");
        } while (n <= 0);

        long tong = 0;
        long giaiThua = 1;
        int demChan = 0;

        for (int i = 1; i <= n; i++) {
            tong += i;
            giaiThua *= i;
            if (i % 2 == 0) demChan++;
        }

        System.out.println("Tổng từ 1 đến n: " + tong);
        System.out.println("Giai thừa của n: " + giaiThua);
        System.out.println("Số lượng số chẵn: " + demChan);
    }
}