
public class Tugas {
    private int id;
    private String namaTugas;
    private String deadline;
    private String status;

    public Tugas(int id, String namaTugas, String deadline, String status) {
        this.id = id;
        this.namaTugas = namaTugas;
        this.deadline = deadline;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getNamaTugas() {
        return namaTugas;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getStatus() {
        return status;
    }
}
