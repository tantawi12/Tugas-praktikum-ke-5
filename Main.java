/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nilaimahasiswa;

/**
 *
 * @author Azra Shifa Fajri
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NPM               : ");
        String npm = input.nextLine();

        System.out.print("Nama Mahasiswa    : ");
        String nama = input.nextLine();

        System.out.print("Nilai Kehadiran   : ");
        double hadir = input.nextDouble();

        System.out.print("Nilai Tugas       : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS         : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS         : ");
        double uas = input.nextDouble();

        double nilaiAkhir = (0.10 * hadir) + (0.20 * tugas) + (0.30 * uts) + (0.40 * uas);

        char grade;
        String ket;

        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) {
            grade = 'A';
            ket = "ISTIMEWA";
        } else if (nilaiAkhir >= 66) {
            grade = 'B';
            ket = "BAIK";
        } else if (nilaiAkhir >= 56) {
            grade = 'C';
            ket = "CUKUP";
        } else if (nilaiAkhir >= 46) {
            grade = 'D';
            ket = "KURANG";
        } else {
            grade = 'E';
            ket = "KURANG SEKALI";
        }

        System.out.println("\n=== HASIL ===");
        System.out.println("NPM Mahasiswa   : " + npm);
        System.out.println("Nama Mahasiswa  : " + nama);
        System.out.println("Nilai Rata-rata : " + nilaiAkhir);
        System.out.println("Grade           : " + grade);
        System.out.println("Keterangan      : " + ket);
    }
}
