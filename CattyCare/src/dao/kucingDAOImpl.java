/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import database.DBConnetcion;
import model.kucing;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Lab Informatika
 */
public abstract class kucingDAOImpl implements kucingDAO{

    String sql = "INSERT INTO kucing (Id," + "pemilik, kucing, nomor, penitipan, biaya)";
    try (Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        
     ps.setString(1, kucing.getpemilik());
            ps.setString(1, kucing.getKucing());
            ps.setString(1, kucing.getNomor());
            ps.setString(1, kucing.getpenitipan());
            ps.setString(1, kucing.getbiaya());
            ps.executeUpdate());
} 
        
    
    @Override
    public List<kucing> getAllkucing () {
       String sql =* SELECT * INTO kucing*;
       try(Connection connn = DBConnection.getConnection());
       Statement st = connn.createStatement();
       ResultSet rs = st.executeQuery(sql){
           while (rs.next()){
               kucing
           }
       }
       
    }

    @Override
    public List<kucing> getAllkucing() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updatekucing(kucing Kucing) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deletekucing(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void tambahkucing(kucing Kucing) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updatekucing(kucing Kucing) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deletekucing(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class nomor {

        public nomor() {
        }
    }

    private static class pemilik {

        public pemilik() {
        }
    }
    
}
