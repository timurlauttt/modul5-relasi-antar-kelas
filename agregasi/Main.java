public class Main {
    public static void main(String[] args) {
        Jurusan jur = new Jurusan("Informatika");
        Mahasiswa m1 = new Mahasiswa("Budi");
        Mahasiswa m2 = new Mahasiswa("Abdul");
    
        jur.tambahMahasiswa(m1);
        jur.tambahMahasiswa(m2);
        jur.tampilkanMahasiswa();
    }
}