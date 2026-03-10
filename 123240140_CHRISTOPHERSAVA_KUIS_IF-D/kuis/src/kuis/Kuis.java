/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kuis;

import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Kuis {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        try {
            System.out.println("Masukkan jumlah mahasiswa : ");
            int jumlah = input.nextInt();
            input.nextLine();
            MahasiswaRegular mahasiswaReguler = new Mahasiswa[];
            Mahasiswa uMahasiswaBewasis = new Mahasiswa[jumlah];
            
            for(int i = 0; i < jumlah; i++){
                
                System.out.println("Mahasiswa ke-"+(i+1));
                
                System.out.println("Masukkan nama mahasiswa: ");
                String nama = input.nextLine();
                
                mahasiswa[i] = new Mahasiswa(nama);
                mahasiswa[i].tampilkanMahasiswa(nama);
            }
            
            boolean jalan = true;
            
            while(jalan){
                System.out.println("\nmenu");
                System.out.println("1.");
            }
        } catch
        // TODO code application logic here
    }
    
}
