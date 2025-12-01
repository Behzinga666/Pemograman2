/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unpas.pp2_d_243040122.modul7;

/**
 *
 * @author SB60142
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManajemenNilaiSiswaApp extends JFrame {
    // Variabel Global (Komponen) [cite: 44, 45, 46]
    private JTextField txtNama;
    private JTextField txtNilai;
    private JComboBox<String> cmbMatkul;
    private JTable tableData;
    private DefaultTableModel tableModel;
    private JTabbedPane tabbedPane;

    // Konstruktor [cite: 150]
    public ManajemenNilaiSiswaApp() {
        setTitle("Aplikasi Manajemen Nilai Siswa");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        // 3. Membuat Panel untuk Tab 1 (Form Input) [cite: 158]
        JPanel panelInput = createInputPanel();
        tabbedPane.addTab("Input Data", panelInput);

        // 4. Membuat Panel untuk Tab 2 (Tabel Data) [cite: 159]
        JPanel panelTabel = createTablePanel();
        tabbedPane.addTab("Daftar Nilai", panelTabel);

        // Menambahkan TabbedPane ke Frame [cite: 160]
        add(tabbedPane);
    }

    // Method untuk membuat desain Tab Input (dengan tombol Reset tambahan)
    private JPanel createInputPanel() {
        // Menggunakan GridLayout (4 baris, 2 kolom) [cite: 59]
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10)); 
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Komponen Nama [cite: 60, 61, 62, 63]
        panel.add(new JLabel("Nama Siswa:"));
        txtNama = new JTextField();
        panel.add(txtNama);

        // Komponen Mata Pelajaran (ComboBox) [cite: 64, 65]
        panel.add(new JLabel("Mata Pelajaran:"));
        String[] matkul = {"Matematika Dasar", "Bahasa Indonesia",
                           "Algoritma dan Pemrograman I", "Praktikum Pemrograman II"}; // [cite: 66, 67]
        cmbMatkul = new JComboBox<>(matkul);
        panel.add(cmbMatkul); // [cite: 68]

        // Komponen Nilai [cite: 69, 70, 71, 72]
        panel.add(new JLabel("Nilai (0-100):"));
        txtNilai = new JTextField();
        panel.add(txtNilai);

        // Panel untuk menampung Tombol Simpan dan Reset (baris terakhir)
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        
        // Tombol Reset (Modifikasi Tugas 4)
        JButton btnReset = new JButton("Reset Input");
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm(); // Panggil method untuk mereset form
            }
        });
        buttonPanel.add(btnReset);

        // Tombol Simpan [cite: 73, 74]
        JButton btnSimpan = new JButton("Simpan Data");
        
        // Event Handling Tombol Simpan [cite: 76, 77]
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesSimpan(); // [cite: 80]
            }
        });
        buttonPanel.add(btnSimpan);

        // Tambahkan buttonPanel ke panel utama
        panel.add(new JLabel("")); // Placeholder kosong di kolom 1
        panel.add(buttonPanel);

        return panel; // [cite: 83]
    }

    // Method baru untuk mereset form (Tugas 4)
    private void resetForm() {
        txtNama.setText(""); // [cite: 133]
        txtNilai.setText(""); // [cite: 134]
        cmbMatkul.setSelectedIndex(0); // [cite: 135]
    }

    // Method untuk membuat desain Tab Tabel (dengan tombol Hapus tambahan)
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout()); // [cite: 90]

        // Setup Model Tabel (Kolom) [cite: 91, 92]
        String[] kolom = {"Nama Siswa", "Mata Pelajaran", "Nilai", "Grade"};
        tableModel = new DefaultTableModel(kolom, 0); // [cite: 93]
        tableData = new JTable(tableModel); // [cite: 94]

        // Membungkus tabel dengan ScrollPane [cite: 95]
        JScrollPane scrollPane = new JScrollPane(tableData);
        panel.add(scrollPane, BorderLayout.CENTER); // [cite: 96]
        
        // --- Modifikasi Tugas 2: Tambah Tombol Hapus ---
        JButton btnHapus = new JButton("Hapus Data Terpilih");
        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = tableData.getSelectedRow(); // [cite: 228]
                if (selectedRow >= 0) { // Jika ada baris yang dipilih [cite: 229]
                    tableModel.removeRow(selectedRow); // Hapus baris [cite: 229]
                    JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
                } else {
                    JOptionPane.showMessageDialog(null, "Pilih baris yang ingin dihapus terlebih dahulu.", 
                                                  "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Tambahkan tombol hapus di bagian bawah panel tabel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(btnHapus);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel; // [cite: 97]
    }

    // Logika Validasi dan Penyimpanan Data
    private void prosesSimpan() {
        // 1. Ambil data dari input [cite: 103]
        String nama = txtNama.getText(); // [cite: 104]
        String matkul = (String) cmbMatkul.getSelectedItem(); // [cite: 105, 106]
        String strNilai = txtNilai.getText(); // [cite: 107]

        // 2. VALIDASI INPUT [cite: 108]

        // Validasi 1a (Tugas 3): Cek apakah nama minimal 3 karakter
        if (nama.trim().length() < 3) {
            JOptionPane.showMessageDialog(this, "Nama harus minimal 3 karakter!",
                    "Error Validasi", JOptionPane.ERROR_MESSAGE);
            return; // Hentikan proses
        }

        // Validasi 1b: Cek apakah nama kosong (sudah tercakup di validasi 1a, tapi tetap jaga struktur)
        if (nama.trim().isEmpty()) { // [cite: 109, 110, 140]
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!",
                    "Error Validasi", JOptionPane.ERROR_MESSAGE); // [cite: 111, 112]
            return; // Hentikan proses [cite: 113]
        }

        // Validasi 2: Cek apakah nilai berupa angka dan dalam range valid [cite: 114]
        int nilai;
        try {
            nilai = Integer.parseInt(strNilai); // [cite: 117, 143]

            // Validasi rentang 0-100 [cite: 118, 147]
            if (nilai < 0 || nilai > 100) { 
                JOptionPane.showMessageDialog(this, "Nilai harus antara 0-100!", // [cite: 119]
                        "Error Validasi", JOptionPane.WARNING_MESSAGE); // [cite: 120]
                return; // [cite: 122]
            }
        } catch (NumberFormatException e) { // [cite: 123, 144, 146]
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka!", // [cite: 124]
                    "Error Validasi", JOptionPane.ERROR_MESSAGE); // [cite: 125]
            return; // [cite: 126]
        }

        // 3. Logika Bisnis (Menentukan Grade) - Menggunakan switch case (Tugas 1)
        String grade;
        // Konversi nilai ke puluhan untuk switch (misal 80-100 -> 8, 70-79 -> 7, dst)
        int nilaiPuluhan = nilai / 10; 
        
        switch (nilaiPuluhan) {
            case 10: // Nilai 100
            case 9:  // Nilai 90-99
            case 8:  // Nilai 80-89
                grade = "A";
                break;
            case 7:  // Nilai 70-79
                grade = "AB";
                break;
            case 6:  // Nilai 60-69
                grade = "B";
                break;
            case 5:  // Nilai 50-59
                grade = "BC";
                break;
            case 4:  // Nilai 40-49
                grade = "C";
                break;
            case 3:  // Nilai 30-39
                grade = "D";
                break;
            default: // Nilai 0-29
                grade = "E";
                break;
        }

        // 4. Masukkan ke Tabel (Update Model) [cite: 131]
        Object[] dataBaris = {nama, matkul, nilai, grade};
        tableModel.addRow(dataBaris);

        resetForm();
        
        JOptionPane.showMessageDialog(this, "Data Berhasil Disimpan!");
        tabbedPane.setSelectedIndex(1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ManajemenNilaiSiswaApp().setVisible(true);
        });
    }
} 
