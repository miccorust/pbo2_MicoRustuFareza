package configDB;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class tbl_pelanggan {
    private String namaDB = "konsul_hukum";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    public int var_idpelanggan = 0;
    public String var_nama = null;
    public String var_alamat = null;
    public String var_email = null;
    public String var_telp = null;
    public boolean validasi = false;

    // === KONSTRUKTOR UNTUK KONEKSI DATABASE ===
    public tbl_pelanggan() {
        try {
            Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // === CREATE / SIMPAN DATA PELANGGAN ===
    public void SimpanPelanggan(int id_pelanggan, String nama, String alamat, String email, String telp) {
        try {
            String sql = "INSERT INTO pelanggan (id_pelanggan, nama, alamat, email, telp) VALUES (?, ?, ?, ?, ?)";
            String cekPrimary = "SELECT * FROM pelanggan WHERE id_pelanggan=?";

            PreparedStatement check = koneksi.prepareStatement(cekPrimary);
            check.setInt(1, id_pelanggan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID pelanggan sudah ada!");
                this.var_idpelanggan = data.getInt("id_pelanggan");
                this.var_nama = data.getString("nama");
                this.var_alamat = data.getString("alamat");
                this.var_email = data.getString("email");
                this.var_telp = data.getString("telp");
                this.validasi = true;
            } else {
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_pelanggan);
                perintah.setString(2, nama);
                perintah.setString(3, alamat);
                perintah.setString(4, email);
                perintah.setString(5, telp);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data pelanggan berhasil disimpan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }

    // === UPDATE DATA PELANGGAN ===
    public void UbahPelanggan(int id_pelanggan, String nama, String alamat, String email, String telp) {
        try {
            String cekData = "SELECT * FROM pelanggan WHERE id_pelanggan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_pelanggan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "UPDATE pelanggan SET nama=?, alamat=?, email=?, telp=? WHERE id_pelanggan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, nama);
                perintah.setString(2, alamat);
                perintah.setString(3, email);
                perintah.setString(4, telp);
                perintah.setInt(5, id_pelanggan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data pelanggan berhasil diperbarui!");
                this.var_idpelanggan = id_pelanggan;
                this.var_nama = nama;
                this.var_alamat = alamat;
                this.var_email = email;
                this.var_telp = telp;
                this.validasi = true;
            } else {
                JOptionPane.showMessageDialog(null, "Data dengan ID tersebut tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat update: " + e.getMessage());
        }
    }

    // === DELETE DATA PELANGGAN ===
    public void HapusPelanggan(int id_pelanggan) {
        try {
            String cekData = "SELECT * FROM pelanggan WHERE id_pelanggan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_pelanggan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "DELETE FROM pelanggan WHERE id_pelanggan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_pelanggan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data pelanggan berhasil dihapus!");
                // reset variabel
                this.var_idpelanggan = 0;
                this.var_nama = null;
                this.var_alamat = null;
                this.var_email = null;
                this.var_telp = null;
                this.validasi = false;
            } else {
                JOptionPane.showMessageDialog(null, "Data dengan ID tersebut tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    }
}
