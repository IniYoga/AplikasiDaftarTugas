AplikasiDaftarTugas
CRUD Daftar Tugas - Java Thread & Database
Latihan/Study Case materi Thread dan Database pada Java (Java Coding Practice - Thread dan Database - 2026).

NIM: F1D02410028
Nama: Yoga Adiguna

Deskripsi

Aplikasi desktop berbasis Java Swing untuk mengelola daftar tugas dengan operasi CRUD (Create, Read, Update, Delete) ke database MySQL "db_tugas" melalui JDBC.

Aplikasi ini memungkinkan pengguna untuk menambahkan tugas, melihat daftar tugas, mengubah informasi tugas, dan menghapus tugas yang sudah tidak diperlukan.

Seluruh operasi akses database dijalankan pada background thread terpisah. Hasil proses database kemudian diperbarui ke antarmuka menggunakan "SwingUtilities.invokeLater()" agar tampilan GUI tetap responsif.

Fitur

- CRUD Data Tugas: Menambah, menampilkan, mengubah, dan menghapus data tugas.
- Pola DAO (Data Access Object): Memisahkan logika akses database ke dalam kelas "TugasDAO".
- PreparedStatement: Menggunakan "PreparedStatement" untuk menjalankan query SQL dengan parameter.
- Transaction: Menggunakan "setAutoCommit(false)", "commit()", dan "rollback()" untuk mengelola transaksi database.
- ResultSet: Membaca hasil query SELECT dari database.
- Multithreading: Menjalankan proses database pada background thread menggunakan "new Thread(...)".
- Pembaruan UI Aman: Memperbarui komponen Swing melalui "SwingUtilities.invokeLater(...)".
- Indikator Status: Menampilkan informasi proses seperti "Saving...", "Updating...", "Deleting...", dan "Memuat data...".
- Kontrol Tombol: Menonaktifkan tombol aksi sementara proses database berlangsung dan mengaktifkannya kembali setelah proses selesai.
- Validasi Input: Memastikan nama tugas dan deadline tidak kosong sebelum data disimpan.
- Konfirmasi Hapus: Menampilkan dialog konfirmasi sebelum menghapus data tugas.
- Tabel Data: Menampilkan daftar tugas menggunakan "JTable".


Yang digunakan : 
- Java (JDK)
- Java Swing (GUI Desktop)
- MySQL
- XAMPP
- MySQL Connector/J (JDBC Driver)
- Visual Studio Code
- Extension Pack for Java

Struktur Proyek : 
AplikasiDaftarTugas/
├── .vscode/
│   └── settings.json
├── lib/
│   └── mysql-connector-j-*.jar
├── src/
│   ├── Main.java
│   ├── Koneksi.java
│   ├── Tugas.java
│   ├── TugasDAO.java
│   └── FormTugas.java
├── bin/
├── screenshot/
│   ├── tambah.png
│   ├── ubah.png
│   └── hapus.png
├── schema.sql
└── README.md

Penjelasan Kode

File| Fungsi
"Koneksi.java"| Mengatur parameter koneksi JDBC dan menyediakan method "getKoneksi()" untuk terhubung ke database MySQL "db_tugas".
"Tugas.java"| Kelas model yang merepresentasikan data tugas dengan atribut ID, nama tugas, deadline, dan status beserta getter.
"TugasDAO.java"| Menangani operasi database tambah, tampil, ubah, dan hapus menggunakan "PreparedStatement", "Connection", transaksi, serta "ResultSet".
"FormTugas.java"| Membangun antarmuka Swing berupa form input, pilihan status, tabel tugas, tombol aksi, dan label status. Setiap proses database dijalankan pada background thread dan hasilnya diperbarui melalui "SwingUtilities.invokeLater()".
"Main.java"| Menjadi titik awal program dan menjalankan GUI melalui "SwingUtilities.invokeLater()".


Tangkapan Layar

1. Tambah Tugas

![Hasil Program](screenshot/tambah.png)

2. Ubah Tugas

![Hasil Program](screenshot/ubah.png)

3. Hapus Tugas

![Hasil Program](screenshot/hapus.png)

Kesimpulan

Aplikasi Daftar Tugas merupakan implementasi CRUD menggunakan Java Swing dan MySQL melalui JDBC, project ini menerapkan pola DAO PreparedStatement, transaksi database, Thread, dan SwingUtilities.invokeLater() untuk menjaga GUI tetap responsif selama proses akses database berlangsung.
