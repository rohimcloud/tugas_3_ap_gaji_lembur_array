# 💼 Tugas Praktikum Ke-3 Algoritma dan Pemrograman Perhitungan Gaji Lembur Karyawan dengan Array

Program Java untuk menghitung total penghasilan karyawan berdasarkan golongan dan jam lembur menggunakan **array sebagai struktur data**.

---

## 📋 Daftar Isi

- [Deskripsi](#deskripsi)
- [Fitur Utama](#fitur-utama)
- [Spesifikasi Program](#spesifikasi-program)
- [Cara Penggunaan](#cara-penggunaan)
- [Contoh Output](#contoh-output)
- [Penjelasan Logika](#penjelasan-logika)
- [Teknologi yang Digunakan](#teknologi-yang-digunakan)

---

## 📝 Deskripsi

Program ini dirancang untuk menghitung total penghasilan karyawan yang terdiri dari:
1. **Gaji Pokok** - Berdasarkan golongan (A, B, atau C)
2. **Gaji Lembur** - Berdasarkan jumlah jam lembur dengan persentase berbeda

Data golongan dan persentase lembur disimpan menggunakan **array**, menerapkan konsep struktur data yang fundamental dalam pemrograman.

---

## ✨ Fitur Utama

✅ **Input Golongan** - Memilih golongan karyawan (A, B, atau C)  
✅ **Input Jam Lembur** - Memasukkan jumlah jam lembur (validasi non-negatif)  
✅ **Perhitungan Otomatis** - Kalkulasi gaji lembur berdasarkan persentase  
✅ **Output Terformat** - Menampilkan hasil dengan format currency rupiah  
✅ **Error Handling** - Validasi input golongan dan jam lembur  

---

## 🔧 Spesifikasi Program

### Data Gaji Pokok per Golongan

| Golongan | Gaji Pokok  |
|----------|------------|
| A        | Rp 5.000.000 |
| B        | Rp 6.500.000 |
| C        | Rp 9.500.000 |

### Persentase Lembur berdasarkan Jam Lembur

| Jam Lembur | Persentase |
|-----------|-----------|
| 0 jam     | 0%        |
| 1 jam     | 30%       |
| 2 jam     | 32%       |
| 3 jam     | 34%       |
| 4 jam     | 36%       |
| ≥ 5 jam   | 38%       |

### Formula Perhitungan

$$\text{Gaji Lembur} = \text{Gaji Pokok} \times \frac{\text{Persentase Lembur}}{100}$$

$$\text{Total Penghasilan} = \text{Gaji Pokok} + \text{Gaji Lembur}$$

---

## 🚀 Cara Penggunaan

### Prasyarat
- Java Development Kit (JDK) 8 atau lebih tinggi
- Command Line / Terminal

### Langkah-Langkah

1. **Compile Program**
   ```bash
   javac GajiLemburArray.java
   ```

2. **Jalankan Program**
   ```bash
   java GajiLemburArray
   ```

3. **Masukkan Input**
   - Pilih golongan: `A`, `B`, atau `C`
   - Masukkan jam lembur: angka ≥ 0

---

## 📊 Contoh Output

### Contoh 1: Golongan A, 3 Jam Lembur
```
Masukkan Golongan (A/B/C): A
Masukkan Jam Lembur (>= 0): 3

===== RINCIAN GAJI KARYAWAN =====
Golongan          : A
Gaji Pokok        : Rp 5,000,000
Jam Lembur        : 3 jam
Gaji Lembur       : Rp 1,700,000
---------------------------------
Total Penghasilan : Rp 6,700,000
```

### Contoh 2: Golongan C, 5 Jam Lembur
```
Masukkan Golongan (A/B/C): C
Masukkan Jam Lembur (>= 0): 5

===== RINCIAN GAJI KARYAWAN =====
Golongan          : C
Gaji Pokok        : Rp 9,500,000
Jam Lembur        : 5 jam
Gaji Lembur       : Rp 3,610,000
---------------------------------
Total Penghasilan : Rp 13,110,000
```

### Contoh 3: Input Tidak Valid
```
Masukkan Golongan (A/B/C): D
Golongan tidak valid. Gunakan A, B, atau C.
```

---

## 💡 Penjelasan Logika

### 1. Penggunaan Array
Program menggunakan dua array untuk menyimpan data:

```java
// Array gaji pokok per golongan
int[] gajiGolongan = {5_000_000, 6_500_000, 9_500_000};
// Index 0 → Golongan A
// Index 1 → Golongan B
// Index 2 → Golongan C

// Array persentase lembur
int[] persenLembur = {30, 32, 34, 36, 38};
// Index 0 → 30% (1 jam)
// Index 1 → 32% (2 jam)
// Index 2 → 34% (3 jam)
// Index 3 → 36% (4 jam)
// Index 4 → 38% (≥5 jam)
```

### 2. Validasi Input
- Golongan harus A, B, atau C (case-insensitive)
- Jam lembur harus ≥ 0 (non-negatif)

### 3. Mapping Index
- Input golongan dipetakan ke index array (A=0, B=1, C=2)
- Jam lembur dipetakan ke index persentase dengan logika if-else

### 4. Perhitungan
- Gaji lembur dihitung berdasarkan persentase yang sesuai
- Format output menggunakan `String.format("%,.0f", value)` untuk tampilan currency

---

## 🛠️ Teknologi yang Digunakan

| Aspek | Detail |
|-------|--------|
| Bahasa Pemrograman | Java |
| Versi JDK | 8 atau lebih tinggi |
| Struktur Data | Array (int[], double) |
| Class Input | java.util.Scanner |
| Format Output | String.format() |

---

## 📚 Konsep Struktur Data yang Diterapkan

### Array (Larik)
- **Definisi**: Kumpulan elemen dengan tipe data sama, diakses via index
- **Keuntungan**: Akses cepat O(1), mudah digunakan untuk data terstruktur
- **Aplikasi**: Menyimpan gaji golongan dan persentase lembur

---

## 👨‍💻 Catatan

**Versi**: 1.0  
**Dibuat untuk**: Tugas Praktikum Ke-3 Algoritma dan Pemrograman