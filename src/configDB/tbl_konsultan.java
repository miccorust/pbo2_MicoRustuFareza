package configDB;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class tbl_konsultan {
    private String namaDB = "konsul_hukum";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    // === Variabel penampung data ===
    public int var_nipkonsultan = 0;
    public String var_namakonsultan = null;
    public String var_email = null;
    public String var_alamat = null;
    public String var_telp = null;
    public boolean validasi = false;

    // === Konstruktor koneksi ke database ===
    public tbl_konsultan() {
        try {
            Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // === CREATE / SIMPAN DATA ===
    public void SimpanKonsultan(int nip_konsultan, String nama_konsultan, String email, String alamat, String telp) {
        try {
            String sql = "INSERT INTO konsultan (nip_konsultan, nama_konsultan, email, alamat, telp) VALUES (?, ?, ?, ?, ?)";
            String cekPrimary = "SELECT * FROM konsultan WHERE nip_konsultan=?";

            PreparedStatement check = koneksi.prepareStatement(cekPrimary);
            check.setInt(1, nip_konsultan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "NIP konsultan sudah ada!");
                this.var_nipkonsultan = data.getInt("nip_konsultan");
                this.var_namakonsultan = data.getString("nama_konsultan");
                this.var_email = data.getString("email");
                this.var_alamat = data.getString("alamat");
                this.var_telp = data.getString("telp");
                this.validasi = true;
            } else {
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, nip_konsultan);
                perintah.setString(2, nama_konsultan);
                perintah.setString(3, email);
                perintah.setString(4, alamat);
                perintah.setString(5, telp);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data konsultan berhasil disimpan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }

    // === UPDATE DATA ===
    public void UpdateKonsultan(int nip_konsultan, String nama_konsultan, String email, String alamat, String telp) {
        try {
            String cekData = "SELECT * FROM konsultan WHERE nip_konsultan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, nip_konsultan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "UPDATE konsultan SET nama_konsultan=?, email=?, alamat=?, telp=? WHERE nip_konsultan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, nama_konsultan);
                perintah.setString(2, email);
                perintah.setString(3, alamat);
                perintah.setString(4, telp);
                perintah.setInt(5, nip_konsultan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data konsultan berhasil diperbarui!");
                this.var_nipkonsultan = nip_konsultan;
                this.var_namakonsultan = nama_konsultan;
                this.var_email = email;
                this.var_alamat = alamat;
                this.var_telp = telp;
                this.validasi = true;
            } else {
                JOptionPane.showMessageDialog(null, "Data konsultan tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat update: " + e.getMessage());
        }
    }

    // === DELETE DATA ===
    public void HapusKonsultan(int nip_konsultan) {
        try {
            String cekData = "SELECT * FROM konsultan WHERE nip_konsultan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, nip_konsultan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "DELETE FROM konsultan WHERE nip_konsultan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, nip_konsultan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data konsultan berhasil dihapus!");
                this.var_nipkonsultan = 0;
                this.var_namakonsultan = null;
                this.var_email = null;
                this.var_alamat = null;
                this.var_telp = null;
                this.validasi = false;
            } else {
                JOptionPane.showMessageDialog(null, "Data konsultan tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    }
}
