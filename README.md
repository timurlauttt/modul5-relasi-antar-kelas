# Relasi Antar Kelas dalam OOP Java

Dokumentasi ini menjelaskan tiga jenis relasi antar kelas dalam pemrograman berorientasi objek (OOP) Java berdasarkan implementasi di modul ini.

---

## 📋 Daftar Isi
1. [Agregasi](#agregasi)
2. [Asosiasi](#asosiasi)
3. [Komposisi](#komposisi)

---

## Agregasi

### Pengertian
**Agregasi** adalah relasi antar kelas dimana satu kelas memiliki koleksi dari kelas lain, tetapi kelas yang dimiliki tersebut dapat hidup independen. Objek yang dimiliki (child) dapat digunakan oleh objek lain (parent).

### Karakteristik
- ✓ Relasi "has-a" (punya)
- ✓ Child dapat hidup tanpa parent
- ✓ Hubungan lemah (weak relationship)
- ✓ Ownership: tidak kuat

### Implementasi di Folder `agregasi/`

#### Class Diagram
```
┌─────────────┐
│   Jurusan   │ ◇────── * Mahasiswa
└─────────────┘
```

#### Penjelasan
- **Jurusan.java**: Kelas utama yang memiliki array dari Mahasiswa
- **Mahasiswa.java**: Kelas yang dapat berdiri sendiri
- Jurusan dapat memiliki banyak Mahasiswa (one-to-many relationship)

#### Kode Contoh
```java
// Jurusan mempunyai koleksi Mahasiswa
private Mahasiswa[] daftar;

public void tambahMahasiswa(Mahasiswa m){
    if(jumlah < daftar.length){
        daftar[jumlah] = m;
        jumlah++;
    }
}
```

#### Penggunaan
```java
Jurusan jurusanTI = new Jurusan("Teknik Informatika");
Mahasiswa mhs1 = new Mahasiswa("Aldo");
Mahasiswa mhs2 = new Mahasiswa("Budi");

jurusanTI.tambahMahasiswa(mhs1);
jurusanTI.tambahMahasiswa(mhs2);
jurusanTI.tampilkanMahasiswa();
```

---

## Asosiasi

### Pengertian
**Asosiasi** adalah relasi umum antar kelas yang menunjukkan adanya hubungan dan interaksi antara dua kelas. Kelas satu dapat menggunakan atau berinteraksi dengan kelas lainnya.

### Karakteristik
- ✓ Relasi paling umum
- ✓ Menunjukkan hubungan dan interaksi
- ✓ Dapat satu arah atau dua arah
- ✓ Tidak ada kepemilikan mutlak

### Implementasi di Folder `asosiasi/`

#### Class Diagram
```
┌────────┐         ┌──────────┐
│ Dosen  │───→     │Mahasiswa │
└────────┘         └──────────┘
```

#### Penjelasan
- **Dosen.java**: Kelas yang berinteraksi dengan Mahasiswa
- **Mahasiswa.java**: Kelas yang menerima interaksi dari Dosen
- Dosen dapat memberi nilai kepada Mahasiswa (asosiasi satu arah)

#### Kode Contoh
```java
// Dosen berinteraksi dengan Mahasiswa
public void beriNilai(Mahasiswa m, int nilai) {
   m.setNilai(nilai);
   System.out.println(nama + " memberi nilai ke " + m.getNama());
}
```

#### Penggunaan
```java
Mahasiswa mhs = new Mahasiswa("Budi");
Dosen dosen = new Dosen("Dr. Sari");

dosen.beriNilai(mhs, 85);
System.out.println("Nilai " + mhs.getNama() + ": " + mhs.getNilai());
```

---

## Komposisi

### Pengertian
**Komposisi** adalah relasi antar kelas dimana satu kelas memiliki bagian-bagian dari kelas lain yang tidak dapat hidup tanpa keseluruhan (whole). Ini merupakan hubungan yang paling kuat dari ketiga relasi.

### Karakteristik
- ✓ Relasi "part-of" (bagian dari)
- ✓ Part tidak dapat hidup tanpa whole
- ✓ Hubungan sangat kuat (strong relationship)
- ✓ Ownership: sangat kuat
- ✓ Lifetime dependency: part bergantung pada whole

### Implementasi di Folder `komposisi/`

#### Class Diagram
```
┌──────────────┐
│   Computer   │ ◆──── CPU
│              │ ◆──── Monitor
└──────────────┘
```

#### Penjelasan
- **Computer.java**: Kelas utama (whole)
- **CPU.java**: Bagian dari Computer
- **Monitor.java**: Bagian dari Computer
- CPU dan Monitor tidak bermakna tanpa Computer

#### Kode Contoh
```java
// Computer membuat dan memiliki CPU dan Monitor
public Computer(String cpuName, String monitorName){
    this.cpu = new CPU(cpuName);           // Dibuat di constructor
    this.monitor = new Monitor(monitorName);  // Dibuat di constructor
}
```

#### Penggunaan
```java
Computer comp = new Computer("Intel i7", "Samsung 24inch");
comp.tampilkanSpesifikasi();
// Output:
// spesifikasi:
// CPU: Intel i7
// Monitor: Samsung 24inch
```

---

## 📊 Perbandingan Ketiga Relasi

| Aspek | Agregasi | Asosiasi | Komposisi |
|-------|----------|----------|-----------|
| **Hubungan** | has-a (lemah) | uses-a | part-of (kuat) |
| **Ownership** | Tidak jelas | Tidak ada | Pasti |
| **Lifetime** | Independen | Independen | Dependent |
| **Notasi UML** | ◇ | → | ◆ |
| **Contoh** | Jurusan ↔ Mahasiswa | Dosen → Mahasiswa | Computer ↔ CPU |

---

## 🎯 Kesimpulan

- **Agregasi**: Digunakan ketika object memiliki koleksi object lain yang dapat eksis terpisah
- **Asosiasi**: Digunakan untuk menunjukkan interaksi atau penggunaan antar kelas
- **Komposisi**: Digunakan ketika suatu object terdiri dari bagian-bagian yang tidak dapat eksis tanpa keseluruhan

Pemahaman ketiga relasi ini sangat penting dalam mendesain aplikasi OOP yang baik dan maintainable.

---

**Dibuat untuk:** Praktikum PBO IF - Modul 5  
**Topik:** Relasi Antar Kelas dalam OOP Java
