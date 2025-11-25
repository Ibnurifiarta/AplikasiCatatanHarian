/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ASUS TUF GAMING
 */
public class Catatan {
   private String judul;
    private String isi;
    private String tanggal; // Tanggal otomatis
    private String password; // Password opsional
    private boolean isLocked; // Status terkunci

    public Catatan(String judul, String isi, String tanggal, String password, boolean isLocked) {
        this.judul = judul;
        this.isi = isi;
        this.tanggal = tanggal;
        this.password = password;
        this.isLocked = isLocked;
    }

    // Getter dan Setter
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getIsi() { return isi; }
    public void setIsi(String isi) { this.isi = isi; }
    
    public String getTanggal() { return tanggal; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public boolean isLocked() { return isLocked; }
    public void setLocked(boolean isLocked) { this.isLocked = isLocked; }

    @Override
    public String toString() {
        // Yang muncul di list: [Tanggal] Judul
        return "[" + tanggal + "] " + judul;
    }
}
