/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.kucing;
import java.util.List;
/**
 *
 * @author Lab Informatika
 */
public interface kucingDAO {
    void tambahkucing( kucing Kucing);
    List<kucing> getAllkucing();
    void updatekucing(kucing Kucing);
    void deletekucing(int id);
}
