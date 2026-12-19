# Evaluasi Kualitas Kode — Repository `expressjs/express`

- **Repository:** https://github.com/expressjs/express
- **Commit Hash:** `43fca52d28a422c8be48fd489cbd4f2d6152bab6`
- **Bahasa:** JavaScript (Node.js)
- **Lisensi:** MIT

## 1. Rekap Metrik Pengukuran

| Metrik | Nilai (`express` / `lib/`) | Standar Ideal | Status | Catatan |
|---|---|---|---|---|
| Total JS Files | 142 file (6 file inti di `lib/`) | - | - | Fokus analisis pada folder `lib/` |
| Total JS LOC | 18.004 baris (2.765 baris di `lib/`) | - | - | Rata-rata file di `lib/` ~460 baris |
| Max File Length (`lib/`) | 1.050 baris (`response.js`) | <= 500 baris | Perlu Perbaikan | 3 file (`response.js`, `application.js`, `request.js`) > 500 baris |
| Duplication (`jscpd` di `lib/`) | 0,25% (7 baris / 1 clone) | <= 3–5% | Memenuhi | Sangat rendah dan bersih dari duplikasi |
| File CC Tertinggi (`lib/`) | 154 (`response.js`), 62 (`application.js`) | <= 20 per method | Perlu Perhatian | Akumulasi banyak cabang `if/else` di satu file besar |

## 2. Identifikasi Temuan Utama & Root Cause (5-Why)

1. **File Terlalu Panjang (`lib/response.js` — 1.050 LOC, `lib/application.js` — 631 LOC, `lib/request.js` — 527 LOC):**
   - *Dampak:* Sulit dinavigasi dan dipelihara karena terlalu banyak method helper digabung dalam satu file.
   - *Root Cause:* Seluruh method objek `res` dan `app` diletakkan di satu file prototipe utama demi kompatibilitas historis Express 4/5.
   - *Rekomendasi:* Pisahkan helper seperti formatting header, cookie, dan content-negotiation ke modul terpisah di `lib/helpers/`.
2. **Kompleksitas Percabangan Tinggi (`response.js` memiliki 153 decision points):**
   - *Dampak:* Banyak jalur eksekusi membuat pengujian semua cabang membutuhkan test case yang sangat banyak.
   - *Rekomendasi:* Pecah method panjang dengan *Extract Method* dan *Guard Clause*.
3. **Duplikasi Minimal (`0,25%`):**
   - *Analisis:* Hanya ditemukan 1 blok duplikat (7 baris) dari 6 file `lib/`, menunjukkan modularisasi `utils.js` sudah berjalan baik.
