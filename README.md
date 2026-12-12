# SolumNFC

[![Download APK](https://img.shields.io/badge/Download_APK-v0.1.0-green)](https://github.com/mbzadegan/SolumNFC/releases/download/v0.1.0/SolumNFC-v0.1.0.apk)

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)

[![Language](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)


An open-source Android application for NFC-F communication and protocol research on SOLUM E-Ink Electronic Shelf Labels (ESLs).

## Project Overview

SolumNFC is an independent research and development project aimed at exploring direct NFC communication with electronic shelf labels using standard Android smartphones, without requiring proprietary gateways or cloud services.

## Target Hardware

| Component | Specification |
|---|---|
| Manufacturer | SOLUM |
| Product | Newton Core+ |
| Model | EL042R8W4C |
| Display | 4.2-inch E-Ink |
| Colors | Black, White, Red, Yellow |
| NFC Controller | 3ALogics TNB132M |
| NFC Technology | NFC-F / FeliCa |
| NFC Standard | JIS X 6319-4 |
| NFC Forum | Type 3 Tag |
| EEPROM | 1024 bytes |
| SRAM | 64 bytes |
| Host Interface | I²C |

## Current Features

- NFC-F tag detection
- Tag ID (IDm) identification
- System Code detection
- PMm identification
- Raw NFC-F command transmission
- NFC response analysis
- NDEF attribute block reading
- EEPROM memory block reading
- Hexadecimal communication logging

## Development Roadmap

- [x] Android application development
- [x] NFC-F communication
- [x] Raw NFC command transmission
- [x] EEPROM memory reading
- [x] TNB132M architecture research
- [ ] Communication log export
- [ ] Fast Bridge Mode investigation
- [ ] SRAM communication
- [ ] Host MCU communication
- [ ] LED control
- [ ] E-Ink image conversion
- [ ] NFC-based display updates

## Development Environment

- Operating System: Debian GNU/Linux
- IDE: Android Studio
- Programming Language: Kotlin
- Build System: Gradle
- Test Device: Google Pixel 9
- Debugging: Wireless ADB
- Android NFC API: android.nfc.tech.NfcF

## Build Instructions

Clone the repository:

```bash
git clone https://github.com/mbzadegan/SolumNFC.git
cd SolumNFC
```

Build the debug APK:

```bash
./gradlew assembleDebug
```

Install on a connected Android device:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Research Status

Standard NFC-F communication and NDEF memory reading have been successfully demonstrated.

The TNB132M Fast Bridge Mode is documented as supporting image transmission. However, its activation commands and the SOLUM host communication protocol remain under investigation.

Display updates have not yet been implemented.

## Disclaimer

This is an independent educational and experimental research project. It is not affiliated with, endorsed by, or sponsored by SOLUM or 3ALogics.

Use this software only with devices you own or are authorized to test.

## License

MIT License

## Author

Mohammad Badie Zadegan

GitHub: https://github.com/mbzadegan
