/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai12;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Bai12 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap co so a: ");
        double a = sc.nextDouble();
        System.out.print("Nhap so mu b: ");
        int b = sc.nextInt();
        double kq = 1;
        if (b >= 0) {
            for (int i = 0; i < b; i++) kq *= a;
        } else {
            for (int i = 0; i < -b; i++) kq *= a;
            kq = 1 / kq;
        }
        System.out.println("Ket qua: " + kq);
    }
}
