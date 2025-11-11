package configDB;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class tbl_pembayaran {
    private String namaDB = "konsul_hukum";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    public int var_idpembayaran = 0;
    public int var_idlayanan = 0;
    public int var_idpelanggan = 0;
    public String var_nama = null;
    public String var_status = null;
    public boolean validasi = false;

    // === KONSTRUKTOR UNTUK KONEKSI ===
    public tbl_pembayaran() {
        try {
            Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.print("Berhasil dikoneksikan ke database");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // === CREATE / INSERT DATA PEMBAYARAN ===
    public void SimpanBayar(int id_pembayaran, int id_layanan, int id_pelanggan, String nama, String status) {
        try {
            String sql = "INSERT INTO pembayaran (id_pembayaran, id_layanan, id_pelanggan, nama, status) VALUES (?, ?, ?, ?, ?)";
            String cekPrimary = "SELECT * FROM pembayaran WHERE id_pembayaran=?";

            PreparedStatement check = koneksi.prepareStatement(cekPrimary);
            check.setInt(1, id_pembayaran);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID pembayaran sudah ada!");
                this.var_idpembayaran = data.getInt("id_pembayaran");
                this.var_idlayanan = data.getInt("id_layanan");
                this.var_idpelanggan = data.getInt("id_pelanggan");
                this.var_nama = data.getString("nama");
                this.var_status = data.getString("status");
                this.validasi = true;
            } else {
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_pembayaran);
                perintah.setInt(2, id_layanan);
                perintah.setInt(3, id_pelanggan);
                perintah.setString(4, nama);
                perintah.setString(5, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }

    // === UPDATE DATA PEMBAYARAN ===
    public void UpdateBayar(int id_pembayaran, int id_layanan, int id_pelanggan, String nama, String status) {
        try {
            String cekData = "SELECT * FROM pembayaran WHERE id_pembayaran=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_pembayaran);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "UPDATE pembayaran SET id_layanan=?, id_pelanggan=?, nama=?, status=? WHERE id_pembayaran=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_layanan);
                perintah.setInt(2, id_pelanggan);
                perintah.setString(3, nama);
                perintah.setString(4, status);
                perintah.setInt(5, id_pembayaran);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
                this.var_idpembayaran = id_pembayaran;
                this.var_idlayanan = id_layanan;
                this.var_idpelanggan = id_pelanggan;
                this.var_nama = nama;
                this.var_status = status;
                this.validasi = true;
            } else {
                JOptionPane.showMessageDialog(null, "Data dengan ID tersebut tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat update: " + e.getMessage());
        }
    }

    // === DELETE DATA PEMBAYARAN ===
    public void HapusBayar(int id_pembayaran) {
        try {
            String cekData = "SELECT * FROM pembayaran WHERE id_pembayaran=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_pembayaran);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "DELETE FROM pembayaran WHERE id_pembayaran=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_pembayaran);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
                // reset variabel setelah dihapus
                this.var_idpembayaran = 0;
                this.var_idlayanan = 0;
                this.var_idpelanggan = 0;
                this.var_nama = null;
                this.var_status = null;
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
