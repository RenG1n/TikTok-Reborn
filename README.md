# TIKTOK REBORN

An independent Android client shell and customization project.

## Current status
Version: 1.0.0-dev  
Platform: Android 10–17 (API 29+)  
Stack: Kotlin, Jetpack Compose, Material 3

This repository currently provides the app foundation and build pipeline. It does **not** claim compatibility with TikTok's private APIs, account authentication, or the official For You feed.

## Build
GitHub Actions builds a debug APK on pushes to `main` and can be run manually. Download it from the workflow run's Artifacts.

## Modules planned
- Region Switcher (off by default; does not guarantee server-side account-region changes)
- Proxy Manager (network configuration only; does not fix recommendation issues)
- Feed controls and repeat filtering for content the app can legitimately access
- Download tools only for content where downloading is permitted and technically supported

## License
No license has been granted yet. All rights reserved unless stated otherwise.
