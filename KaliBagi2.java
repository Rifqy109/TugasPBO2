/* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 *Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template*/
package KaliBagi2;
import java.util.Scanner;
/* @author RIFQY KURNIAWAN FATTAHILLAH*/
public class KaliBagi2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input bilangan
        System.out.print("Masukkan bilangan: ");
        int x = input.nextInt();

        // Perkalian dengan 2 tanpa operator *
        int hasilKali = x << 1;

        // Pembagian dengan 2 tanpa operator /
        int hasilBagi = x >> 1;

        // Output hasil
        System.out.println("Hasil " + x + " x 2 = " + hasilKali);
        System.out.println("Hasil " + x + " / 2 = " + hasilBagi);
    }
}