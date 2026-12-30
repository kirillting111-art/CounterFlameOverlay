# CounterFlameOverlay

Android floating **debug/demo panel** built with a native Android overlay service.

## What this build does
- Requests Android's standard "Display over other apps" permission.
- Shows a movable-window-style demo panel above other apps.
- Provides UI switches for demo labels, demo distance, and a demo FOV indicator.

These switches are visual placeholders only. This project does **not** read Counter Flame memory, inspect other players, modify gameplay, automate aiming, or provide a working ESP/aim-assist system. Real game data should only be connected through an official developer/debug API in a game build you control.

## Build
Pushes to `main` trigger GitHub Actions. Open **Actions → Android APK build** and download the `CounterFlameOverlay-debug-apk` artifact after the run succeeds.

You can also run the workflow manually from the Actions tab.
