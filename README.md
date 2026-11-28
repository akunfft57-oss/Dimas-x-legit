# WA Simulator Premium — Black & Green

Aplikasi ini adalah **simulator antarmuka lokal**. Freeze, Blank, Delay, dan Force Close hanya memengaruhi halaman simulator ini. Tidak ada pesan atau gangguan yang dikirim ke WhatsApp, nomor hanya dipakai sebagai teks lokal.

## Menjalankan di komputer atau Android
1. Instal Node.js versi 18 atau lebih baru.
2. Ekstrak ZIP.
3. Buka terminal di folder project.
4. Jalankan:
   ```bash
   npm install
   npm start
   ```
5. Buka `http://localhost:3000` di browser.

Di Android, jalankan melalui terminal lokal yang mendukung Node.js, lalu buka alamat localhost tersebut.

## Akun demo
- Username: `owner`
- Password: `owner123`
- Activation key: `DEMO-WA-2026`

Aktivasi akun baru membuat akun demo dengan password awal `ubah-password`. Untuk demo lokal, ubah password melalui `data/users.json` setelah akun dibuat.

## Struktur
- `public/` — HTML, CSS, JavaScript frontend.
- `server.js` — backend Express dan API login/aktivasi.
- `data/users.json` — data akun lokal (dibuat otomatis).

## Catatan
- Kredensial contoh hanya untuk pengujian lokal. Jangan deploy konfigurasi demo ini ke internet tanpa menambahkan hashing password, sesi autentikasi, rate limiting, validasi lebih ketat, dan HTTPS.
- TikTok downloader hanya memvalidasi dan membuka tautan TikTok; tidak mengunduh konten atau menghapus watermark.
- Jadwal sholat membuka pencarian jadwal berdasarkan kota.
- Next.js tidak diperlukan untuk versi ini. Express menyajikan frontend statis dan API dalam satu server agar instalasi lebih sederhana.
