# ASTROLOG Launcher

An original Android launcher project for Minecraft: Java Edition, with a purple galaxy visual identity.

## Project status

This repository starts the native Android application foundation. The first milestone is a reproducible Android APK build and the ASTROLOG launcher interface. A successful UI build is **not** yet a playable Minecraft launcher: the Java game engine, Microsoft authentication, version installation, and Modrinth package installation must be integrated and tested separately.

## Planned milestones

- [x] Native Android project and CI APK build
- [x] ASTROLOG purple/galaxy home interface foundation
- [ ] Integrate a compatible Android Minecraft Java engine and preserve its license
- [ ] Microsoft sign-in and local profiles
- [ ] Minecraft version installation/selection and Java runtime management
- [ ] Modrinth mod, shader, and resource-pack browsing/install flow
- [ ] CherryMC server panel (`cherrymc.online`)
- [ ] Test installation and actual game launch on target Android devices

## Build

Open this project in Android Studio and run `:app:assembleDebug`, or download the debug APK from the GitHub Actions workflow artifact after a successful run.

## License

ASTROLOG-authored code will be licensed under Apache-2.0. Any third-party game engine or libraries retain their original licenses and notices. ASTROLOG is not affiliated with Mojang or Microsoft.