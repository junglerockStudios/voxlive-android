# VoxLive — Real-Time AI Call Translator

VoxLive is an Android project for bilingual, low-latency conversations. The first milestone is a native Android app shell and a reproducible debug APK build.

## Current milestone
- Native Kotlin + Jetpack Compose interface.
- Two-way language selection and call-control UI.
- Android microphone permission and audio-call foreground service declaration.
- GitHub Actions workflow to build and upload a debug APK.

## Important platform boundary
The Internet-call mode will be implemented using a signaling service plus WebRTC and a speech/translation pipeline. Those services require provider configuration and credentials; none are embedded in this repository.

The SIM-call mode is a separate compatibility track. Ordinary third-party Android apps cannot freely capture, replace, or inject the audio of cellular calls. VoxLive will not claim otherwise. We will investigate supported Telecom/CallScreening/default-dialer and accessibility-safe integrations, and clearly label what each Android version/device permits.

## Build
GitHub Actions runs `./gradlew assembleDebug` on pushes and pull requests. The resulting APK is uploaded as a workflow artifact.

## Privacy
Microphone use must be visible and permission-based. Do not record or store calls without clear user consent and compliance with applicable laws.
