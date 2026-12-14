# Counter v2.0

An Android counter app built with Java and XML layouts.

- `minSdk` / `targetSdk` / `compileSdk`: API 34
- Tap `+` to increment, `−` to decrement, or `Reset` to return to 0.
- The count is preserved when the Activity is recreated, such as during rotation.
- Android Studio SDK path: `D:\Android\Sdk`

Open this directory in Android Studio, wait for Gradle Sync, select an emulator or a phone with USB debugging enabled, and click Run.

You can also build from the project root:

```powershell
.\gradlew.bat assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.
