class Dosen {
    String nama;
}

class Mahasiswa {
    String nama;
}

public class Data {
    public static void main(String[] args) {
        Dosen d = new Dosen();
        d.nama = "Pak Iman";

        Mahasiswa m = new Mahasiswa();
        m.nama = "Akbar";

        System.out.println(d.nama + " adalah dosen di Fakultas Teknik.");
        System.out.println(m.nama + " adalah mahasiswa Fakultas Teknik.");
    }
}