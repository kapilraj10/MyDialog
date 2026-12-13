# Run MyDialog in Android Studio

MyDialog uses Android Gradle Plugin **9.4.1**, the included Gradle **9.6.0** wrapper, and **Android SDK 32**. Use Android Studio's bundled JDK if it is version **17 or newer**. For testing, use a device running Android 8.0 (API 26) or later. Android 12L (API 32) is a good choice for an emulator. [Android Gradle Plugin 9.4 compatibility](https://developer.android.com/build/releases/agp-9-4-0-release-notes)

## 1. Open and configure the project

1. In Android Studio, click **Open** and select the `MyDialog` folder containing `settings.gradle` and `gradlew`. If the first Gradle sync fails, finish the setup below and sync again.
2. Open **File > Settings > Build, Execution, Deployment > Build Tools > Gradle**. On macOS, start from **Android Studio > Settings**. Choose the **Gradle wrapper** and set **Gradle JDK** to Android Studio's bundled **JBR** or another installed JDK 17 or newer. [Android Studio Gradle JDK settings](https://developer.android.com/build/jdks)
3. Open **Tools > SDK Manager**. Under **SDK Platforms**, install **Android 12L (API 32)**. Under **SDK Tools**, install **Android SDK Platform-Tools** and **Android SDK Build-Tools 36.0.0**. Use **Show Package Details** to select the exact Build-Tools version. Install **Android Emulator** here if you plan to use a virtual device. [SDK Manager documentation](https://developer.android.com/studio/intro/update#sdk-manager)
4. In the project root, check that `sdk.dir` in `local.properties` matches the **Android SDK Location** shown in SDK Manager. The value for this workspace is below.

   ```properties
   sdk.dir=/home/kapil/Android/Sdk
   ```

5. Choose **File > Sync Project with Gradle Files**. The first sync may need internet access to download Gradle and project dependencies.

## 2. Choose a device and run the app

- **Emulator.** Open **Tools > Device Manager**, create a phone virtual device, and choose an **API 32** system image. Download the image if prompted, then start the emulator. [Android emulator setup](https://developer.android.com/studio/run/managing-avds)
- **Physical phone.** Enable **Developer options** and **USB debugging**, connect the phone with a USB data cable, and accept the debugging prompt on the phone. [Run on a hardware device](https://developer.android.com/studio/run/device)

Select the **app** run configuration and your device in the Android Studio toolbar. Click **Run ▶**. Once MyDialog opens, press the device's **Back** button or use its Back gesture. The exit dialog should appear. Tap **No** to dismiss it or **Yes** to close the app.

## If Gradle sync fails

| Error | What to check |
| --- | --- |
| `Unsupported class file major version` or an incompatible JVM message | Select the **Gradle wrapper** and the bundled **JBR** in Android Studio's Gradle settings, then sync again. [Gradle Java compatibility](https://docs.gradle.org/current/userguide/compatibility.html#java) |
| `Provider.forUseAtConfigurationTime()` | Check that the root `build.gradle` uses Android Gradle Plugin **9.4.1** and Android Studio uses the **9.6.0** Gradle wrapper. The previous 7.1.1 plugin calls an API removed in Gradle 9. |
| `SDK location not found` or `Failed to find target with hash string 'android-32'` | Check `sdk.dir` in `local.properties` and confirm **Android 12L (API 32)** is installed in that SDK. |
| Android Studio says it cannot sync Android Gradle Plugin 9.4.1 | Use an Android Studio version that supports AGP 9.4, such as **Rabbit 3**. [Android Studio and AGP compatibility](https://developer.android.com/studio/releases#android_gradle_plugin_and_android_studio_compatibility) |
