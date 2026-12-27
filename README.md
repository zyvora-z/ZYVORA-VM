# ZYVORA VM

ZYVORA VM is an Android ARM64 virtual-machine app project targeting x86 PC guests.

## Current QEMU build

The **ZYVORA VM - QEMU Android Build** workflow builds a branded APK from the pinned Limbo Android/QEMU codebase (tag `v6.0.1-LimboEmulator`) and compiles the QEMU `x86_64-softmmu` target for Android `arm64-v8a`. The output is uploaded as the Actions artifact:

`ZYVORA-VM-ARM64-QEMU-APK`

Run it from GitHub Actions → **ZYVORA VM - QEMU Android Build** → **Run workflow**.

The build is configured for x86 guests, so it is intended to support Windows XP and x86_64 guests such as TempleOS, subject to the guest image and machine configuration. Windows 7 is expected to be slow on ARM64 devices using software translation.

## Important implementation and licensing note

The QEMU frontend/native integration in this build is based on Limbo PC Emulator, pinned to `v6.0.1-LimboEmulator`. Limbo is GPL-2.0-or-later; its copyright notices and license files are retained in the upstream source used by the build. This repository's current workflow brands the APK as ZYVORA VM; it does **not** yet replace the upstream emulator interface with a fully custom ZYVORA interface.

The original ZYVORA Android shell remains in `app/`. The QEMU build workflow currently compiles the upstream Android frontend with the ZYVORA application ID and app label. The source and build recipe are intentionally explicit rather than presenting an unintegrated shell as a working emulator.

## Device notes

- Target host ABI: Android ARM64 (`arm64-v8a`)
- Guest target: QEMU `x86_64-softmmu` (supports x86 PC guests)
- Software CPU emulation is compute-intensive. Windows XP is the practical first target; Windows 7 may be very slow on mid-range phones.
- Users must provide their own legally obtained ISO files.

## Original app shell

The initial Kotlin application shell is in `app/src/main`. It is not the QEMU runtime by itself.
