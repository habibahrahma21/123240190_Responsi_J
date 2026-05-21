/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cattycare;
import controller. kucingController;
import model.kucing;
import javax.swing.*;
import .java.swing.tableDefaultTableModel;
import java.awt.*;
import .java.utill.List;
import javax.swing.table.DefaultTableModel;
        
/**
 *
 * @author Lab Informatika
 */
public class CattyCare extends JFrame  {

    private kucingController controller;
    // komposiis variabel
    private JTable table.kucing;
    private DefaultTableModel tableModel;
    
    // komposisi table 
    private JTextField txt id;
    private JTextField txt penerima ;
    private JTextField txt kucing ;
    private JTextField txt nomor ;
    private JTextField txt penitpan ;
    private JTextField txt biaya ;
    
    // tombol jadi 
    private JButton updateKucingButton;
    
    // simpan 
    private int kucing =1;

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        conteoller = now kucingController;
        int componet;
    }
    
    private void unit comomenets () {
        setTittle"aplikasi kucing";
    }
    
}
