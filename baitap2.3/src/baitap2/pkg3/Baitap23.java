/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitap2.pkg3;

/**
 *
 * @author tucon
 */
import java.util.Scanner;
import java.time.LocalDate;

public class Baitap23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();
        System.out.print("Nhập năm sinh: ");
        int namSinh = sc.nextInt();
        
        int namHienTai = LocalDate.now().getYear();
        int tuoi = namHienTai - namSinh;
        
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Tuổi: " + tuoi);
        
        if (tuoi >= 18) {
            System.out.println("Kết quả: Đủ tuổi lao động");
        } else {
            System.out.println("Kết quả: Chưa đủ tuổi lao động");
        }
    }
}
