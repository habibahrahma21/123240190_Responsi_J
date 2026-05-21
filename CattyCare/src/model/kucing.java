/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class kucing {

    public static String getpemilik() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public static String getkucing() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public static String getnomor() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /**
     *
     */
    private int Id;
    private String pemilik;
    private String kucing;
    private String nomor;
    private int penitipan;
    private int biaya;

    public kucing() {
    }

    public kucing kucing(int Id, String pemilik, String kucing, String nomor, int penitipan, int biaya) {
        this.Id = Id;
        this.pemilik = pemilik;
        this.kucing = kucing;
        this.nomor = nomor;
        this.penitipan = penitipan;
        this.biaya = biaya;
        return null;
    }
// getter setter

    public int Id getid() {
        return Id;
    }
    
    public String getPemilik() {
        return pemilik;
    }

    public void getPemilik(String pemilik) {
        this.pemilik = pemilik;
    }

    public String getKucing() {
        return kucing;
    }

    public void getKucing(String kucing) {
        this.kucing = kucing;
    }

    public String getNomor() {
        return nomor;
    }

    public void getNomor(String nomor) {
        this.nomor = nomor;
    }

    public int penitipan() {
        return penitipan;
    }

    public void getPenitipan(int penitipan) {
        this.penitipan = penitipan;
    }

    public int biaya() {
        return biaya;
    }

    public void getBiaya(int biaya) {
        this.biaya = biaya;
    }

}
