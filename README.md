# MONKE LIVE — Android starter

This repository contains a native Android starter app and a GitHub Actions workflow that builds an installable debug APK.

## Build

Open the **Actions** tab and run **Build MONKE LIVE APK**, or push a commit to `main`. The workflow builds `app/build/outputs/apk/debug/app-debug.apk` and uploads it as the `monke-live-debug-apk` artifact.

## Install

Download the APK from the successful workflow run's **Artifacts** section. Install it on a compatible Android/Quest device using your normal approved installation method.

## Current app scope

- Requests Android's built-in screen-capture consent each time.
- Records screen video to the app-specific Movies folder.
- Shows an ongoing Android notification while recording.
- Does not capture microphone or game audio.
- Does not silently capture the display.
- Does not include Meta sign-in, TikTok streaming, AI speech moderation, OCR, or speaker identification yet.

Quest OS may restrict screen capture or protected app surfaces. A successful APK build does not guarantee that every Quest app or game can be captured. Recording should only be used with the knowledge and agreement of everyone involved.

## Technical

- Android application ID: `com.unborn.monkelive`
- Minimum Android API: 29
- Target Android API: 34
- Compile SDK: 35
- Android Gradle Plugin: 8.7.3
- Gradle: 8.9
- JDK: 17
