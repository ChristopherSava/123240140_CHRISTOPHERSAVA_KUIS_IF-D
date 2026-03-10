/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author Lab Informatika
 */
public abstract class MahasiswaRegular extends Mahasiswa implements Penilaian {
    private int nilai[];
    public MahasiswaRegular(String nama){
        super(nama);
    }
    public int [] getNilai(){
        return nilai;
    }
    public void setNilai(int [] nilai){
        this.nilai = nilai;
    }
    
    @Override
    public void tampilkanData(){
        System.out.println("Nama Mahasiswa : " + nama);
    }
    
    @Override
    public void inputNilai(int nilai[], int data) throws InvalidInput{
        for(int i = 0; i < data; i++){
            throw new InvalidInput("Input nama tidak valid : "+nama);
        }
        this.setNilai(nilai);
    }
    
    @Override
    public void hitungNilaiAkhir() {
        int nilaiAkhir = 0;
        int addNilai[] = this.getNilai();
        for(int i = 0; i < this.getNilai().length; i++){
            nilaiAkhir += addNilai[i];
        }
        System.out.println("Nilai akhir"+nilaiAkhir);
    }

}
