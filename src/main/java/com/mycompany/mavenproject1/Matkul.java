/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Jasmine Kayla
 */
public class Matkul {
    String namaMk;
    int sks;
    String kodeMk;
    
 public Matkul(String namaMk, int sks, String kodeMk) {
        this.namaMk = namaMk;
        this.sks = sks;
        this.kodeMk = kodeMk;
    }

 
//    getter
    public String getNamaMk() {
        return namaMk;
    }

    public int getSks() {
        return sks;
    }

    public String getKodeMk() {
        return kodeMk;
    }

    public void tampilkanInformasi() {
        System.out.println("Matkul      : " + namaMk);
        System.out.println("SKS : " + sks);
        System.out.println("Kode mata kuliah   : " + kodeMk);
        System.out.println("---------------------------------------------");
    }
}