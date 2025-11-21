# TUBES PRAKTIKUM PBO
# 🚗 Program Bengkel Modifikasi Mobil

Program ini merupakan aplikasi konsol berbasis Java yang memungkinkan pengguna untuk memodifikasi sebuah mobil dengan memilih berbagai part seperti Engine, ECU, Tire, BodyKit, dan Exhaust. Pengguna juga dapat menambahkan part baru ke dalam file `.txt` serta menyimpan konfigurasi mobil ke file `garage.txt`.

---

## 📦 Persiapan Awal

Sebelum menjalankan program, pastikan file berikut tersedia:
- `Engine.txt`
- `ECU.txt`
- `Tire.txt`
- `BodyKit.txt`
- `Exhaust.txt`

---


## Berikut penjelasan tiap fitur:

## 1. Lihat Spesifikasi Mobil
Menampilkan semua konfigurasi mobil saat ini, meliputi:
- Nama mobil
- Engine yang digunakan
- Kekuatan mesin (HP)
- ECU yang terpasang
- Tire
- BodyKit
- Exhaust

Fitur ini digunakan untuk mengecek hasil modifikasi yang sudah diterapkan.

---

## 2. Pilih Engine
- Program membaca daftar engine dari `Engine.txt`.
- Menampilkan daftar engine lengkap dengan harga, tipe mesin, dan HP.
- User memilih nomor engine.
- Engine baru diterapkan ke mobil dan HP mobil akan berubah mengikuti engine tersebut.
- Jika sebelumnya sudah ada ECU terpasang, efek ECU otomatis diterapkan ulang.

---

## 3. Pilih ECU
- Membaca data ECU dari `ECU.txt`.
- Menampilkan list ECU lengkap dengan harga dan persentase tambahan HP.
- HP mobil akan bertambah sesuai persentase ECU terhadap HP saat ini.
- ECU yang dipilih disimpan pada data mobil.

---

## 4. Pilih Tire
- Membaca daftar ban dari `Tire.txt`.
- User memilih jenis ban yang ingin dipasang.
- Hanya memengaruhi estetika atau tipe ban, tidak menambah HP.

---

## 5. Pilih BodyKit
- Membaca daftar bodykit dari `BodyKit.txt`.
- User memilih bodykit yang tersedia.
- BodyKit hanya menjadi bagian tampilan mobil.

---

## 6. Pilih Exhaust
- Membaca daftar exhaust dari `Exhaust.txt`.
- Menampilkan nama exhaust, tipe knalpot, dan harga.
- Exhaust yang dipilih diterapkan ke mobil.

---

## 7. Tambah Part Baru ke File TXT
Fitur ini memungkinkan user menambahkan part baru ke salah satu file data.  
User memilih file yang ingin ditambah, lalu memasukkan data sesuai format yang telah ditentukan.  
Data akan ditambahkan ke akhir file secara otomatis.

---

## 8. Simpan Konfigurasi Mobil ke File
- Menyimpan konfigurasi mobil ke dalam file `garage.txt`.
- Format penyimpanan:

---

Program ini menyediakan simulasi modifikasi mobil yang interaktif menggunakan file eksternal sebagai sumber data part. Pengguna dapat:
- Melihat spesifikasi mobil
- Mengganti part mobil
- Menambahkan part baru ke file
- Menyimpan hasil modifikasi

Semua fitur saling terhubung sehingga program mudah digunakan dan fleksibel untuk dikembangkan lebih lanjut.


