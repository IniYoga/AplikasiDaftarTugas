
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FormTugas extends JFrame {

    private JTextField namaField;
    private JTextField deadlineField;
    private JComboBox<String> statusBox;

    private JButton tambahButton;
    private JButton ubahButton;
    private JButton hapusButton;
    private JButton bersihkanButton;

    private JLabel labelStatus;

    private DefaultTableModel model;
    private JTable tabel;

    private TugasDAO dao = new TugasDAO();

    private int idDipilih = -1;

    public FormTugas() {
        setTitle("Aplikasi Daftar Tugas");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));

        namaField = new JTextField();
        deadlineField = new JTextField();

        statusBox = new JComboBox<>(
            new String[]{"Belum Selesai", "Selesai"}
        );

        panelForm.add(new JLabel("Nama Tugas"));
        panelForm.add(namaField);

        panelForm.add(new JLabel("Deadline (yyyy-mm-dd)"));
        panelForm.add(deadlineField);

        panelForm.add(new JLabel("Status"));
        panelForm.add(statusBox);

        tambahButton = new JButton("Tambah");
        ubahButton = new JButton("Ubah");
        hapusButton = new JButton("Hapus");
        bersihkanButton = new JButton("Bersihkan");

        JPanel panelTombol = new JPanel();
        panelTombol.add(tambahButton);
        panelTombol.add(ubahButton);
        panelTombol.add(hapusButton);
        panelTombol.add(bersihkanButton);

        model = new DefaultTableModel(
            new String[]{"ID", "Nama Tugas", "Deadline", "Status"}, 0
        );

        tabel = new JTable(model);
        labelStatus = new JLabel("Siap digunakan");
        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));

        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(labelStatus, BorderLayout.SOUTH);
        tambahButton.addActionListener(e -> tambahTugas());
        ubahButton.addActionListener(e -> ubahTugas());
        hapusButton.addActionListener(e -> hapusTugas());
        bersihkanButton.addActionListener(e -> bersihkanForm());

        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                if (baris != -1) {
                    idDipilih = Integer.parseInt(
                        model.getValueAt(baris, 0).toString()
                    );
                    namaField.setText(
                        model.getValueAt(baris, 1).toString()
                    );
                    deadlineField.setText(
                        model.getValueAt(baris, 2).toString()
                    );
                    statusBox.setSelectedItem(
                        model.getValueAt(baris, 3).toString()
                    );
                }
            }
        });

        setVisible(true);
        muatData();
    }

    private void aturTombol(boolean aktif) {
        tambahButton.setEnabled(aktif);
        ubahButton.setEnabled(aktif);
        hapusButton.setEnabled(aktif);
        bersihkanButton.setEnabled(aktif);
    }

    private void isiTabel(ArrayList<Tugas> daftarTugas) {
        model.setRowCount(0);
        for (Tugas tugas : daftarTugas) {
            model.addRow(new Object[]{
                tugas.getId(),
                tugas.getNamaTugas(),
                tugas.getDeadline(),
                tugas.getStatus()
            });
        }
    }

    private void muatData() {
        aturTombol(false);
        labelStatus.setText("Memuat data...");
        new Thread(() -> {
            try {
                ArrayList<Tugas> daftarTugas = dao.tampilkanTugas();
                SwingUtilities.invokeLater(() -> {
                    isiTabel(daftarTugas);
                    labelStatus.setText("Data berhasil dimuat.");
                    aturTombol(true);
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    labelStatus.setText("Gagal memuat data.");
                    aturTombol(true);

                    JOptionPane.showMessageDialog(
                        this,
                        e.getMessage()
                    );
                });
            }

        }).start();
    }

    private void tambahTugas() {
        String nama = namaField.getText().trim();
        String deadline = deadlineField.getText().trim();
        String status = statusBox.getSelectedItem().toString();
        if (nama.isEmpty() || deadline.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Nama tugas dan deadline harus diisi."
            );

            return;
        }
        Tugas tugas = new Tugas(0, nama, deadline, status);
        aturTombol(false);
        labelStatus.setText("Saving...");

        new Thread(() -> {
            try {
                boolean berhasil = dao.tambahTugas(tugas);
                ArrayList<Tugas> daftarTugas = dao.tampilkanTugas();
                SwingUtilities.invokeLater(() -> {
                    isiTabel(daftarTugas);
                    if (berhasil) {
                        labelStatus.setText("Tugas berhasil ditambahkan.");
                    } else {
                        labelStatus.setText("Tugas gagal ditambahkan.");
                    }
                    bersihkanForm();
                    aturTombol(true);
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    labelStatus.setText("Gagal menyimpan tugas.");
                    aturTombol(true);
                    JOptionPane.showMessageDialog(this, e.getMessage());
                });
            }
        }).start();
    }

    private void ubahTugas() {
        if (idDipilih == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Pilih tugas yang ingin diubah dari tabel."
            );
            return;
        }
        String nama = namaField.getText().trim();
        String deadline = deadlineField.getText().trim();
        String status = statusBox.getSelectedItem().toString();
        if (nama.isEmpty() || deadline.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Nama tugas dan deadline harus diisi."
            );
            return;
        }
        Tugas tugas = new Tugas(idDipilih, nama, deadline, status);
        aturTombol(false);
        labelStatus.setText("Updating...");
        new Thread(() -> {
            try {
                boolean berhasil = dao.ubahTugas(tugas);
                ArrayList<Tugas> daftarTugas = dao.tampilkanTugas();
                SwingUtilities.invokeLater(() -> {
                    isiTabel(daftarTugas);
                    if (berhasil) {
                        labelStatus.setText("Tugas berhasil diubah.");
                    } else {
                        labelStatus.setText("Tugas gagal diubah.");
                    }
                    bersihkanForm();
                    aturTombol(true);
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    labelStatus.setText("Gagal mengubah tugas.");
                    aturTombol(true);
                    JOptionPane.showMessageDialog(this, e.getMessage());
                });
            }
        }).start();
    }

    private void hapusTugas() {
        if (idDipilih == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Pilih tugas yang ingin dihapus dari tabel."
            );
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Apakah kamu yakin ingin menghapus tugas ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        aturTombol(false);
        labelStatus.setText("Deleting...");

        new Thread(() -> {
            try {
                boolean berhasil = dao.hapusTugas(idDipilih);
                ArrayList<Tugas> daftarTugas = dao.tampilkanTugas();
                SwingUtilities.invokeLater(() -> {
                    isiTabel(daftarTugas);
                    if (berhasil) {
                        labelStatus.setText("Tugas berhasil dihapus.");
                    } else {
                        labelStatus.setText("Tugas gagal dihapus.");
                    }
                    bersihkanForm();
                    aturTombol(true);
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    labelStatus.setText("Gagal menghapus tugas.");
                    aturTombol(true);
                    JOptionPane.showMessageDialog(this, e.getMessage());
                });
            }
        }).start();
    }

    private void bersihkanForm() {
        idDipilih = -1;
        namaField.setText("");
        deadlineField.setText("");
        statusBox.setSelectedIndex(0);
        tabel.clearSelection();
    }
}
