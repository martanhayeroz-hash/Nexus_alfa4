# NEXUS Alpha v2

A fuller Android starter project for NEXUS. Upload the contents of this folder to one GitHub repository; you do not need to create files individually.

## Build an APK
1. Download and extract this ZIP.
2. Create one empty GitHub repository.
3. Upload all extracted files and folders to the repository root.
4. Open **Actions** → **Build NEXUS APK**. It also runs automatically on pushes to `main` or `master`.
5. Download `NEXUS-Alpha-v2-debug` from the workflow run's Artifacts.

## What works in this build
- Multi-screen NEXUS dashboard and feature navigation.
- Hardware overview: device/build details, Android/API version, CPU architecture, RAM estimate, storage capacity/free space.
- Persistent accent color preference.
- Feedback form saved locally on the device (not sent to the owner).
- ZIP creation from selected files using Android's file picker and Storage Access Framework.
- QR code generation and PNG export using ZXing.
- Feature pages explain what each module does and clearly show whether it is local, planned, or requires a backend.

## Not live yet
Online accounts, chat, groups, channels, AI, cloud file transfer, wallet, token transfers, Premium billing/gifting, referral rewards, owner moderation, abuse evidence, and SafeGuard enforcement need backend services and security review. Their screens are integration-ready explanations, not fake working services.

## Backend integration plan
See `docs/BACKEND_INTEGRATION.md` and `docs/API_CONTRACT.md`. Never put provider secret keys, service-role keys, payment secrets, or admin credentials in the APK or public GitHub repository. The Android app should call your own HTTPS backend; the backend talks to Supabase, AI providers, storage, and payment providers.

## Toolchain
Android Gradle Plugin 8.7.3, Gradle 8.9, JDK 17, compile SDK 35, min SDK 23 (Android 6.0). Build output is a debug APK, not a Play Store-ready signed release.
