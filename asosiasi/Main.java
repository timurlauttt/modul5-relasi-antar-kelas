public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Budi");
        Dosen dosen = new Dosen("Pak Andi");

        dosen.beriNilai(mhs, 90);
        System.out.println("Nilai: " + mhs.getNilai());
    }
}