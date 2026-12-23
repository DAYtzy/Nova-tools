# Nova Tools

Kumpulan tools ringan untuk HP, logikanya ditulis dengan Kotlin/JS.

Demo: https://nova-tools-phi.vercel.app

## Fitur
- Bagi tagihan (dibulatkan ke atas per Rp100)
- Hitung kata dan karakter
- Buat kata sandi acak
- Kompres foto (diproses di HP, tidak diunggah)
- Info HP: layar, status online, baterai (jika browser mendukung)
- Stopwatch
- Tes layar untuk piksel mati

## File
- `Main.kt`, `Hp.kt`: logika aplikasi
- `page.html`: tampilan, dengan penanda `//APP` untuk hasil compile
- `build.sh`: compile Kotlin lalu membuat `public/index.html`

## Build
Butuh Linux, Java 17, `curl`, dan `unzip`.

    bash build.sh

## Deploy di Vercel
- Framework: Other
- Install command: `dnf install -y java-17-amazon-corretto-headless unzip`
- Build command: `bash build.sh`
- Output directory: `public`
