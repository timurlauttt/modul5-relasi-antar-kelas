public class Jurusan {
    private String namaJurusan;

    private Mahasiswa[] daftar;

    private int jumlah;

    public Jurusan(String namaJurusan){
        this.namaJurusan = namaJurusan;
        this.daftar = new Mahasiswa[10];
        this.jumlah = 0;
    }

    public void tambahMahasiswa(Mahasiswa m){
        if(jumlah < daftar.length){
            daftar[jumlah] = m;
            jumlah++;
        }else{
            System.out.println("Jurusan penuh");
        }
    }

    public void tampilkanMahasiswa(){
        System.out.println("Jurusan:" + namaJurusan);
        for (int i=0; i<jumlah; i++){
            System.out.println("-" + daftar[i].getNama());
        }
    }
}
