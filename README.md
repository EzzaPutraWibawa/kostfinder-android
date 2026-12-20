# KostFinder — Android Boarding House Finder

Aplikasi Android berbasis **Kotlin** dan **Jetpack Compose (Material 3)** untuk mencari, membandingkan, memesan (*booking*), serta mengelola data kost secara *real-time* menggunakan **Firebase** dan **Cloudinary**.

> **Catatan Kontribusi:** Proyek ini dikembangkan secara kolaboratif oleh tim mahasiswa Program Studi Teknologi Informasi Universitas Udayana (Pemrograman Mobile, 2025).  
> **Peran Saya (Ezza Putra Wibawa):** Android / Kotlin Developer (Team Project) — berkontribusi dalam pengembangan antarmuka Jetpack Compose, alur autentikasi & manajemen data pengguna/kost dengan Firebase, serta integrasi unggah gambar Cloudinary.

## Fitur Utama

### Mode Pengguna (Pencari Kost)
- **Autentikasi & Profil:** Splash Screen, Login, Registrasi, Edit Profil, serta halaman Tentang, Privasi, dan Syarat Ketentuan.
- **Eksplorasi & Pencarian Kost:** Beranda (*HomeScreen*), daftar kost lengkap, pencarian & filter kost, daftar favorit, serta halaman detail kost beserta galeri foto dan ulasan.
- **Booking & Ulasan:** Riwayat pemesanan (*BookingHistoryScreen*) dan pengelolaan ulasan pengguna (*MyReviewsScreen*).

### Mode Admin (Pengelola Kost)
- **Manajemen Data Kost:** Panel admin (*AdminScreen*) untuk menambah dan memperbarui data kost (*EditKostScreen*), harga, fasilitas, status ketersediaan, serta unggah gambar ke Cloudinary.
- **Sinkronisasi Real-Time:** Data kost, pengguna, rating, dan booking tersinkronisasi melalui Cloud Firestore.

## Tech Stack
- **Bahasa & UI:** Kotlin, Jetpack Compose (Material 3), Navigation Compose, ViewModel, Coil
- **Backend & Storage Cloud:** Firebase Authentication, Cloud Firestore, Firebase Storage
- **Media Upload:** Cloudinary Android SDK (`MediaManager`)
- **Build System:** Gradle Kotlin DSL (`compileSdk 34`, `minSdk 24`)

## Menjalankan di Lokal
1. Salin berkas konfigurasi contoh dan isi kredensial proyek Firebase/Cloudinary Anda sendiri:
   - Salin `app/google-services.json.example` menjadi `app/google-services.json` dari konsol Firebase Anda.
   - Salin `local.properties.example` menjadi `local.properties` lalu isi `sdk.dir`, `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, dan `CLOUDINARY_API_SECRET`.
2. Buka proyek menggunakan **Android Studio** (atau jalankan `./gradlew assembleDebug` di terminal).

## Tim Pengembang (Pemrograman Mobile E — Universitas Udayana, 2025)
- Ida Bagus Gede Zikye Artha Dwana (2305551027)
- Ida Bagus Rayindra Satyananda (2305551101)
- Komang Very Dharmasuta (2305551119)
- **Ezza Putra Wibawa (2305551144)**
