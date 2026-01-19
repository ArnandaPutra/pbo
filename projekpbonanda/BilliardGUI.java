package lib.projectNanda;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BilliardGUI extends JFrame {

    private JTextField txtNama, txtUmur, txtDurasi;
    private JComboBox<String> cbMeja;
    private JTextArea areaHasil;

    private String[] jenisMeja = {"Standar", "VIP", "Eksklusif"};
    private double[] tarif = {20000, 35000, 50000};

    public BilliardGUI() {
        setTitle("Sistem Manajemen Billiard");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Nama"));
        txtNama = new JTextField();
        panel.add(txtNama);

        panel.add(new JLabel("Umur"));
        txtUmur = new JTextField();
        panel.add(txtUmur);

        panel.add(new JLabel("Durasi (jam)"));
        txtDurasi = new JTextField();
        panel.add(txtDurasi);

        panel.add(new JLabel("Jenis Meja"));
        cbMeja = new JComboBox<>(jenisMeja);
        panel.add(cbMeja);

        JButton btnHitung = new JButton("Hitung Biaya");
        JButton btnReset = new JButton("Reset");
        panel.add(btnHitung);
        panel.add(btnReset);

        areaHasil = new JTextArea(8, 20);
        areaHasil.setEditable(false);

        btnHitung.addActionListener(e -> hitung());
        btnReset.addActionListener(e -> reset());

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(areaHasil), BorderLayout.CENTER);
    }

    private void hitung() {
        try {
            String nama = txtNama.getText();
            int umur = Integer.parseInt(txtUmur.getText());
            double durasi = Double.parseDouble(txtDurasi.getText());

            int index = cbMeja.getSelectedIndex();

            TransaksiBilliard transaksi =
                new TransaksiBilliard(
                    nama,
                    umur,
                    durasi,
                    jenisMeja[index],
                    tarif[index]
                );

            areaHasil.setText(transaksi.getRingkasan());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Input tidak valid!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void reset() {
        txtNama.setText("");
        txtUmur.setText("");
        txtDurasi.setText("");
        areaHasil.setText("");
        cbMeja.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new BilliardGUI().setVisible(true);
    }
}

