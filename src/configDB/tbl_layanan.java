package configDB;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class tbl_layanan {
    private String namaDB = "konsul_hukum";
    private String url = "jdbc:mysql://localhost:3306/" + namaDB;
    private String username = "root";
    private String password = "";
    private Connection koneksi;

    public int var_idlayanan = 0;
    public String var_namalayanan = null;
    public int var_nipkonsultan = 0;
    public String var_namakonsultan = null;
    public boolean validasi = false;

    // === KONSTRUKTOR UNTUK KONEKSI DATABASE ===
    public tbl_layanan() {
        try {
            Driver mysqldriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqldriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // === CREATE / SIMPAN DATA LAYANAN ===
    public void SimpanLayanan(int id_layanan, String nama_layanan, int nip_konsultan, String nama_konsultan) {
        try {
            String sql = "INSERT INTO layanan (id_layanan, nama_layanan, nip_konsultan, nama_konsultan) VALUES (?, ?, ?, ?)";
            String cekPrimary = "SELECT * FROM layanan WHERE id_layanan=?";

            PreparedStatement check = koneksi.prepareStatement(cekPrimary);
            check.setInt(1, id_layanan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID layanan sudah ada!");
                this.var_idlayanan = data.getInt("id_layanan");
                this.var_namalayanan = data.getString("nama_layanan");
                this.var_nipkonsultan = data.getInt("nip_konsultan");
                this.var_namakonsultan = data.getString("nama_konsultan");
                this.validasi = true;
            } else {
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_layanan);
                perintah.setString(2, nama_layanan);
                perintah.setInt(3, nip_konsultan);
                perintah.setString(4, nama_konsultan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data layanan berhasil disimpan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
        }
    }

    // === UPDATE DATA LAYANAN ===
    public void UbahLayanan(int id_layanan, String nama_layanan, int nip_konsultan, String nama_konsultan) {
        try {
            String cekData = "SELECT * FROM layanan WHERE id_layanan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_layanan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "UPDATE layanan SET nama_layanan=?, nip_konsultan=?, nama_konsultan=? WHERE id_layanan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, nama_layanan);
                perintah.setInt(2, nip_konsultan);
                perintah.setString(3, nama_konsultan);
                perintah.setInt(4, id_layanan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data layanan berhasil diperbarui!");
                this.var_idlayanan = id_layanan;
                this.var_namalayanan = nama_layanan;
                this.var_nipkonsultan = nip_konsultan;
                this.var_namakonsultan = nama_konsultan;
                this.validasi = true;
            } else {
                JOptionPane.showMessageDialog(null, "Data layanan tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat update: " + e.getMessage());
        }
    }

    // === DELETE DATA LAYANAN ===
    public void HapusLayanan(int id_layanan) {
        try {
            String cekData = "SELECT * FROM layanan WHERE id_layanan=?";
            PreparedStatement check = koneksi.prepareStatement(cekData);
            check.setInt(1, id_layanan);
            ResultSet data = check.executeQuery();

            if (data.next()) {
                String sql = "DELETE FROM layanan WHERE id_layanan=?";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setInt(1, id_layanan);
                perintah.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data layanan berhasil dihapus!");
                this.var_idlayanan = 0;
                this.var_namalayanan = null;
                this.var_nipkonsultan = 0;
                this.var_namakonsultan = null;
                this.validasi = false;
            } else {
                JOptionPane.showMessageDialog(null, "Data layanan tidak ditemukan!");
                this.validasi = false;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
        }
    }
}
