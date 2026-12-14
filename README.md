# Threshold tuner for the HR desk

![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3DDC84) ![on-device](https://img.shields.io/badge/inference-on--device-orange)

## What's new

**0.1.0** — first cut

- Pairwise comparison across a batch
- FAR and FRR for every threshold
- Equal-error and strict-FAR suggestions
- Maths is unit tested without a phone

**Unreleased** — planned

- CSV export of the sweep
- Plot FAR/FRR curves
- Separate runs per lighting condition
- Pick the threshold for a target FAR automatically

## About

Helps you pick a match threshold for the hires from your own photos instead of guessing. HR matches a new starter to the photo they supplied during onboarding.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Getting started

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Links

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
