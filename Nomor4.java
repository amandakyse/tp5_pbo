package tp5_pbo;

import java.util.Scanner;
public class Nomor4 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("== mengambil bilangan ganjil dan menghitungnya ==");
        System.out.print("Masukkan banyak angka : ");
        int banyakAngka = input.nextInt();

        int totalPenjumlahan = 0;
        int angkaGanjil = 1;

        System.out.println("Output Angka Ganjil:");
        
        for (int i = 1; i <= banyakAngka; i++) {
            System.out.print(angkaGanjil + " ");
            totalPenjumlahan += angkaGanjil;
            
            // Angka ganjil berikutnya selalu +2
            angkaGanjil += 2; 
        }

        System.out.println(); // Pindah baris
        System.out.println("Total penjumlahan : " + totalPenjumlahan);
        System.out.println("------------------------------------------");
    }
}