/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author DADADADA
 */
public class tbl_pemimpin {
    private String namaDB = "konsul_hukum";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public int var_nip = 0;
    public String var_nama = null;
    public String var_alamat = null;
    public String var_email = null;
    public String var_telp = null;
    public boolean validasi = false;
  
    public tbl_pemimpin(){
    try {
           Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
           DriverManager.registerDriver(mysqldriver);
           koneksi = DriverManager.getConnection(url,username,password);
           System.out.print("Berhasil dikoneksikan");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, error.getMessage());
                
        }
    }
    public void SimpanPemimpin(int nip_pemimpin, String nama, String alamat, String email,String telp){
        try {
            String sql = "insert into pemimpin(nip_pemimpin, nama, alamat,email, telp) values (?, ?, ?, ?, ?)";
            
            String cekPrimary = "select * from pemimpin where nip_pemimpin=?";
            
            PreparedStatement check = koneksi.prepareStatement(cekPrimary);
            
            check.setInt(1, nip_pemimpin); 
            ResultSet data = check.executeQuery();// untuk menangkap data satu baris
            if (data.next()){ //apabila datanya true maka data nya ada 
                JOptionPane.showMessageDialog(null, "NIP Pemimpin sudah terdaftar");
                this.var_nip = data.getInt("nip_pemimpin");
                this.var_nama = data.getString("nama");
                this.var_alamat = data.getString("alamat");
                this.var_email = data.getString("email");
                this.var_telp = data.getString("telp");
            }else{
                this.validasi = false;
                this.var_nip = 0;
                this.var_nama = null;
                this.var_alamat = null;
                this.var_email = null;
                this.var_telp = null;
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, nip_pemimpin);
            perintah.setString(2, nama);
            perintah.setString(3, alamat);
            perintah.setString(4, email);
            perintah.setString(5, telp);
            perintah.executeUpdate();
            }
            
            JOptionPane.showMessageDialog(null, "berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
        }
    }
    public void ubahPemimpin(int nip_pemimpin, String nama, String alamat, String email,String telp){
        try {
            String sql = "update pemimpin set nama =?,alamat =?,email =?,telp =? where nip_pemimpin =?";
                   
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, nama); 
            perintah.setString(2, alamat);
            perintah.setString(3, email);
            perintah.setString(4, telp);
            perintah.setInt(5, nip_pemimpin);
            
            perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
        }
    }
    public void hapusPemimpin(int nip_pemimpin){
        try {
            String sql = "delete from pemimpin where  nip_pemimpin = ?";
                   
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setInt(1, nip_pemimpin);
            perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            
        }
    }
}


