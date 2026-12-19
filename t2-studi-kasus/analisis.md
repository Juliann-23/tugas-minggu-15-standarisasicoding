# Lembar Kerja Analisis Kualitas Kode (T2)

**Nama:**
**NIM:** E41252596
**File:** `UserService.java`

## 1. Perhitungan Cyclomatic Complexity (Manual)

Rumus praktis: `CC = 1 + (jumlah decision point)`

| Baris | Decision Point | Jenis |
|-------|----------------|-------|
| 5 | `if (type.equals("admin"))` | `if` |
| 6 | `if (age > 18)` | `if` |
| 7 | `if (isActive)` | `if` |
| 8 | `if (role.equals("super"))` | `if` |
| 19 | `else if (type.equals("user"))` | `else if` |
| 20 | `if (age > 18)` | `if` |
| **Total** | **N = 6** | — |
| **CC** | **1 + 6 = 7** (atau ~9 jika `else` ikut dihitung per cabang) | — |

## 2. Code Smell Teridentifikasi

| No | Code Smell | Lokasi (`file:line`) | Bukti |
|----|------------|----------------------|-------|
| 1 | Many Parameters | `UserService.java:2-4` | Method `processUser` menerima 7 parameter sekaligus (`> 4`). |
| 2 | Deep Nesting | `UserService.java:5-18` | Percabangan `if` bersarang sampai 4 level (`> 3` level). |
| 3 | Magic String & Magic Number | `UserService.java:5,6,8,19,20` | Nilai `"admin"`, `"super"`, `"user"`, dan angka `18` ditulis langsung tanpa konstanta. |
| 4 | Primitive Obsession | `UserService.java:2-4` | Data user dikirim sebagai 7 tipe primitif terpisah, bukan 1 objek/record `UserRequest`. |
| 5 | Long Method / Single Responsibility | `UserService.java:2-27` | Satu method mencampur logika validasi admin, regular user, dan fallback sekaligus. |

## 3. Usulan Refactoring

| No | Smell | Refactoring | Alasan |
|----|-------|-------------|--------|
| 1 | Many Parameters & Primitive Obsession | Introduce Parameter Object (`UserRequest` record) | Mengelompokkan data user ke satu objek sehingga signature method lebih bersih. |
| 2 | Deep Nesting | Guard Clause / Early Return | Mengurangi indentasi bersarang dari 4 level menjadi maksimal 1 level di tiap method. |
| 3 | Magic String / Number | Replace Magic Literal with Constant | Memakai konstanta `MINIMUM_ADULT_AGE`, `TYPE_ADMIN`, `TYPE_USER`, `ROLE_SUPER` agar mudah dirawat. |
| 4 | Long Method | Extract Method | Memecah logika menjadi `processAdmin` dan `processRegularUser` agar lebih modular. |

## 4. Perbandingan Manual vs Hasil Refactor

| Metrik | Sebelum (`UserService.java`) | Sesudah (`UserServiceRefactored.java`) | Selisih |
|--------|-------------------------------|----------------------------------------|---------|
| Max Nesting Level | 4 level | 1 level | -3 level |
| Parameter Method | 7 parameter | 1 objek (`UserRequest`) | -6 parameter |
| Max CC per Method | 7 | 4 (`processUser`, `processAdmin`) & 2 (`processRegularUser`) | Lebih modular |
| Magic Literals | 6 literal | 0 (pakai konstanta) | -6 |

## 5. Kesimpulan Pembelajaran

1. Nilai Cyclomatic Complexity di bawah 10 belum tentu berarti kode mudah dibaca jika tingkat *nesting*-nya dalam (4 level).
2. Menggabungkan *Guard Clause*, *Extract Method*, dan *Parameter Object* membuat kode jauh lebih rapi, mudah diuji, dan bebas *NullPointerException* jika `type` bernilai `null`.
