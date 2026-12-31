# Musiqa

[![Android APK](https://github.com/oyatillosadullayev55-u/Musiqa-pleyer-ilovasi/actions/workflows/android.yml/badge.svg)](https://github.com/oyatillosadullayev55-u/Musiqa-pleyer-ilovasi/actions/workflows/android.yml)

Android uchun Flutter audio pleyer. Mahalliy ijro internet talab qilmaydi. Ilova bilan audio fayllar tarqatilmaydi.

## Foydalanish

1. **Kutubxonani ochish** tugmasini bosing. Android so‘raganda audio kutubxonangizga ruxsat bering.
2. Nomi, ijrochisi yoki albomi bo‘yicha qidiring. Ro‘yxat Android MediaStore musiqa sifatida belgilagan fayllardan tuziladi.
3. Trekni tanlang. Pastki panel orqali ijro, aralashtirish, takrorlash, ovoz, tezlik va uyqu taymerini boshqaring.
4. Ruxsat rad etilgan bo‘lsa, kutubxonadan sozlamalarni oching. Ruxsat berib qaytgach, qidiruvni yangilang.

YouTube oynasi uchun internet zarur. Standart konfiguratsiyada havoladan foydalaning. Nom bo‘yicha YouTube qidiruviga alohida API kaliti kerak. Maxfiy kalitni repozitoriyga yozmang.

## Android APK

[Actions](https://github.com/oyatillosadullayev55-u/Musiqa-pleyer-ilovasi/actions/workflows/android.yml) sahifasidagi muvaffaqiyatli ishning **Artifacts** bo‘limidan **Musiqa-Android** arxivini yuklang. Ichida Musiqa.apk va SHA-256 tekshiruv fayli bor. Arxiv 30 kun saqlanadi.

Android SDK, JDK 17 va Dart 3.13.4 bilan mos Flutter o‘rnating.

```sh
flutter doctor
flutter pub get
flutter test
flutter analyze --no-fatal-infos
flutter build apk --release
```

APK manzili `build/app/outputs/flutter-apk/app-release.apk`. Release rejimi sinov kaliti bilan imzolanadi. Play Store uchun doimiy kalit va o‘zingizga tegishli application ID sozlang. Turli CI ishlarining imzosi farq qilishi mumkin.

## Tuzilma

- [Android kutubxonasi](android/app/src/main/kotlin/com/example/music_player/MainActivity.kt) audio ro‘yxatini alohida oqimda o‘qiydi. Ulashishda tanlangan fayl uchun vaqtinchalik o‘qish huquqi beriladi.
- [MusicLibrary](lib/services/music_library.dart) Android versiyasiga qarab ruxsat so‘raydi.
- [PlayerPage](lib/screens/player_page.dart) ijro va navbatni boshqaradi.
- [Testlar](test/widget_test.dart) navbat chegaralari, aralashtirish va bo‘sh pleyer boshqaruvini qamrab oladi.

Telefonda ruxsatni rad etish va qayta berish, ketma-ket tez trek tanlash, fayl ulashish va uyqu taymerini alohida tekshiring.
