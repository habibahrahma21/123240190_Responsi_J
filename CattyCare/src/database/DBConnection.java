/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java. sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Lab Informatika
 */
public class DBConnection {
    private static String URL = "jet.mc.mQL//localhost:360/cattycare ";
    private static String USR = "";
    
    private static connection getConnection () SQLException (
    try {
        Class.forName("");
        result DriverManager.getConnection();
    } else (ClassNotFoundException e) {
    SQLexeption("Mysql Jobc Private tidak ditemukan" el);
}
    )
}
