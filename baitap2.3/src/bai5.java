/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tucon
 */
import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int n = sc.nextInt();
        double[] diem = new double[n];

        nhapMang(diem);
        System.out.print("\nDanh sách điểm: ");
        xuatMang(diem);

        double dtb = tinhDiemTrungBinh(diem);
        System.out.println("\nĐiểm trung bình: " + dtb);
        System.out.println("Xếp loại: " + xepLoai(dtb));
    }

    public static void nhapMang(double[] arr) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Nhập điểm SV thứ " + (i + 1) + ": ");
            arr[i] = sc.nextDouble();
        }
    }

    public static void xuatMang(double[] arr) {
        for (double d : arr) System.out.print(d + " ");
    }

    public static double tinhDiemTrungBinh(double[] arr) {
        double tong = 0;
        for (double d : arr) tong += d;
        return tong / arr.length;
    }

    public static String xepLoai(double dtb) {
        if (dtb >= 8.0) return "Giỏi";
        if (dtb >= 6.5) return "Khá";
        if (dtb >= 5.0) return "Trung bình";
        return "Yếu";
    }
}