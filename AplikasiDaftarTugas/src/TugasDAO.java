
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;

public class TugasDAO {
    public boolean tambahTugas(Tugas tugas) throws SQLException {
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            throw new SQLException("Koneksi database gagal.");
        }
        try {
            koneksi.setAutoCommit(false);
            String sql = "INSERT INTO tugas (nama_tugas, deadline, status) VALUES (?, ?, ?)";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setString(1, tugas.getNamaTugas());
            ps.setDate(2, Date.valueOf(tugas.getDeadline()));
            ps.setString(3, tugas.getStatus());
            int hasil = ps.executeUpdate();
            ps.close();
            koneksi.commit();
            return hasil > 0;

        } catch (SQLException e) {

            koneksi.rollback();
            throw e;
        } finally {
            koneksi.close();
        }
    }

    public ArrayList<Tugas> tampilkanTugas() throws SQLException {
        ArrayList<Tugas> daftarTugas = new ArrayList<>();
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            throw new SQLException("Koneksi database gagal.");
        }
        String sql = "SELECT * FROM tugas ORDER BY id ASC";
        try {
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Tugas tugas = new Tugas(rs.getInt("id"),rs.getString("nama_tugas"),rs.getString("deadline"),rs.getString("status"));
                daftarTugas.add(tugas);
            }
            rs.close();
            ps.close();

        } finally {

            koneksi.close();
        }

        return daftarTugas;
    }

    public boolean ubahTugas(Tugas tugas) throws SQLException {
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            throw new SQLException("Koneksi database gagal.");
        }
        try {
            koneksi.setAutoCommit(false);
            String sql = "UPDATE tugas SET nama_tugas = ?, deadline = ?, status = ? WHERE id = ?";
            PreparedStatement ps = koneksi.prepareStatement(sql);

            ps.setString(1, tugas.getNamaTugas());
            ps.setDate(2, Date.valueOf(tugas.getDeadline()));
            ps.setString(3, tugas.getStatus());
            ps.setInt(4, tugas.getId());
            int hasil = ps.executeUpdate();

            ps.close();
            koneksi.commit();
            return hasil > 0;
        } catch (SQLException e) {

            koneksi.rollback();
            throw e;

        } finally {

            koneksi.close();
        }
    }

    public boolean hapusTugas(int id) throws SQLException {
        Connection koneksi = Koneksi.getKoneksi();
        if (koneksi == null) {
            throw new SQLException("Koneksi database gagal.");
        }
        try {
            koneksi.setAutoCommit(false);
            String sql = "DELETE FROM tugas WHERE id = ?";
            PreparedStatement ps = koneksi.prepareStatement(sql);
            ps.setInt(1, id);
            int hasil = ps.executeUpdate();
            ps.close();
            koneksi.commit();
            return hasil > 0;
        } catch (SQLException e) {

            koneksi.rollback();
            throw e;

        } finally {

            koneksi.close();
        }
    }
}
