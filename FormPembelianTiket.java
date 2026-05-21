import com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.*;

public class FormPembelianTiket extends JFrame {

    private JTextField txtNama, txtJumlah,
            txtHarga, txtFasilitas, txtCari;

    private JComboBox<String> cmbKategori;

    private JTable tabel;

    private DefaultTableModel model;

    private TableRowSorter<DefaultTableModel> sorter;

    private Connection conn =
            config.getKoneksi();

    public FormPembelianTiket() {

        setTitle(
                "Museum Kanvas Pusaka - Tiket Masuk"
        );

        setSize(780,600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        panel.setLayout(null);

        setContentPane(panel);

        JLabel lblNama =
                new JLabel("Nama Pengunjung:");

        JLabel lblKategori =
                new JLabel("Kategori Tiket:");

        JLabel lblJumlah =
                new JLabel("Jumlah Tiket:");

        JLabel lblHarga =
                new JLabel("Total Harga:");

        JLabel lblFasilitas =
                new JLabel("Fasilitas:");

        JLabel lblCari =
                new JLabel("Cari:");

        txtNama = new JTextField();

        cmbKategori =
                new JComboBox<>(
                        new String[]{
                                "Reguler",
                                "VIP",
                                "VVIP"
                        }
                );

        txtJumlah = new JTextField("1");

        txtHarga = new JTextField();

        txtFasilitas = new JTextField();

        txtCari = new JTextField();

        txtHarga.setEditable(false);

        txtFasilitas.setEditable(false);

        lblNama.setBounds(30,30,120,25);

        txtNama.setBounds(160,30,200,25);

        lblKategori.setBounds(30,70,120,25);

        cmbKategori.setBounds(160,70,200,25);

        lblJumlah.setBounds(30,110,120,25);

        txtJumlah.setBounds(160,110,200,25);

        lblHarga.setBounds(30,150,120,25);

        txtHarga.setBounds(160,150,200,25);

        lblFasilitas.setBounds(30,190,120,25);

        txtFasilitas.setBounds(160,190,200,25);

        JPanel tombolPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                0
                        )
                );

        tombolPanel.setBounds(30,230,720,40);

        JButton btnBaru =
                new JButton("Baru");

        JButton btnTambah =
                new JButton("Tambah");

        JButton btnEdit =
                new JButton("Edit");

        JButton btnHapus =
                new JButton("Hapus");

        JButton btnCetak =
                new JButton("Cetak Struk");

        JButton btnCetakSemua =
                new JButton("Cetak Semua");

        JButton btnKeluar =
                new JButton("Keluar");

        styleButton(btnBaru, "🆕", "#4CAF50");
        styleButton(btnTambah, "➕", "#2196F3");
        styleButton(btnEdit, "✏️", "#FFC107");
        styleButton(btnHapus, "❌", "#F44336");
        styleButton(btnCetak, "🧾", "#9C27B0");
        styleButton(btnCetakSemua, "📄", "#00BCD4");
        styleButton(btnKeluar, "🚪", "#607D8B");

        tombolPanel.add(btnBaru);
        tombolPanel.add(btnTambah);
        tombolPanel.add(btnEdit);
        tombolPanel.add(btnHapus);
        tombolPanel.add(btnCetak);
        tombolPanel.add(btnCetakSemua);
        tombolPanel.add(btnKeluar);

        lblCari.setBounds(30,280,50,25);

        txtCari.setBounds(80,280,580,25);

        String[] kolom = {
                "ID",
                "Nama",
                "Kategori",
                "Jumlah",
                "Harga",
                "Fasilitas"
        };

        model =
                new DefaultTableModel(
                        null,
                        kolom
                );

        tabel = new JTable(model);

        sorter =
                new TableRowSorter<>(model);

        tabel.setRowSorter(sorter);

        JScrollPane scrollPane =
                new JScrollPane(tabel);

        scrollPane.setBounds(30,320,720,200);

        panel.add(lblNama);
        panel.add(txtNama);

        panel.add(lblKategori);
        panel.add(cmbKategori);

        panel.add(lblJumlah);
        panel.add(txtJumlah);

        panel.add(lblHarga);
        panel.add(txtHarga);

        panel.add(lblFasilitas);
        panel.add(txtFasilitas);

        panel.add(tombolPanel);

        panel.add(lblCari);
        panel.add(txtCari);

        panel.add(scrollPane);

        JTableHeader header =
                tabel.getTableHeader();

        header.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        header.setBackground(
                new Color(60,63,65)
        );

        header.setForeground(Color.WHITE);

        tabel.setRowHeight(24);

        tabel.setGridColor(
                new Color(100,100,100)
        );

        tabel.setSelectionBackground(
                new Color(75,110,175)
        );

        cmbKategori.addActionListener(
                e -> hitungHarga()
        );

        txtJumlah.addCaretListener(
                e -> hitungHarga()
        );

        txtCari.getDocument()
                .addDocumentListener(
                        new DocumentListener() {

                            public void insertUpdate(DocumentEvent e) {
                                filter();
                            }

                            public void removeUpdate(DocumentEvent e) {
                                filter();
                            }

                            public void changedUpdate(DocumentEvent e) {
                                filter();
                            }

                            private void filter() {

                                String keyword =
                                        txtCari.getText();

                                sorter.setRowFilter(
                                        keyword.isEmpty()
                                                ? null
                                                : RowFilter.regexFilter(
                                                "(?i)" + keyword
                                        )
                                );
                            }
                        }
                );

        btnBaru.addActionListener(
                e -> clearForm()
        );

        btnTambah.addActionListener(
                e -> tambahData()
        );

        btnEdit.addActionListener(
                e -> editData()
        );

        btnHapus.addActionListener(
                e -> hapusData()
        );

        btnKeluar.addActionListener(
                e -> System.exit(0)
        );

        tabel.getSelectionModel()
                .addListSelectionListener(
                        e -> isiFormDariTabel()
                );

        loadTabel();
    }

    private void hitungHarga() {

        String kategori =
                (String) cmbKategori.getSelectedItem();

        int jumlah = 1;

        try {

            jumlah =
                    Integer.parseInt(
                            txtJumlah.getText()
                    );

        } catch(Exception ignored) {}

        int hargaSatuan =
                switch(kategori) {

                    case "VIP" -> 100000;

                    case "VVIP" -> 150000;

                    default -> 50000;
                };

        int total =
                hargaSatuan * jumlah;

        txtHarga.setText(
                String.valueOf(total)
        );

        String fasilitas =
                switch(kategori) {

                    case "VIP" ->
                            "Tour Guide";

                    case "VVIP" ->
                            "Minuman + Tour Guide + Makan";

                    default ->
                            (jumlah >= 5)
                                    ? "Tour Guide"
                                    : "--";
                };

        txtFasilitas.setText(fasilitas);
    }

    private void isiFormDariTabel() {

        int row =
                tabel.getSelectedRow();

        if(row >= 0) {

            txtNama.setText(
                    model.getValueAt(row,1).toString()
            );

            cmbKategori.setSelectedItem(
                    model.getValueAt(row,2).toString()
            );

            txtJumlah.setText(
                    model.getValueAt(row,3).toString()
            );

            txtHarga.setText(
                    model.getValueAt(row,4).toString()
            );

            txtFasilitas.setText(
                    model.getValueAt(row,5).toString()
            );
        }
    }
}