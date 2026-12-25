# Cooli — Android Application

Kotlin Android client for the Cooli platform, currently focused on the authentication experience.

## Features

- Splash screen and home activity
- Login, registration and forgot-password screens
- Firebase Authentication integration
- ViewModel and repository separation, XML layouts and Material UI

## Technology

Kotlin, Android SDK, AndroidX ViewModel/LiveData, Firebase Auth, Google Play services, Gradle Kotlin DSL. App module: minimum SDK 24; compile/target SDK 36.

## Getting started

```sh
git clone https://github.com/lokeshkumarrongali/CooliApp.git
cd CooliApp
./gradlew assembleDebug
```

Alternatively, open the root project in Android Studio, sync Gradle, configure Firebase with your own Android app settings, and run on a supported emulator/device. On Windows use `gradlew.bat assembleDebug`. The build depends on the matching SDK and Firebase setup.

## Project structure

- `app/src/main/java/com/example/cooliapp/ui/` — activities
- `repository/AuthRepository.kt` — authentication logic
- `viewmodel/` — authentication and splash state
- `app/src/main/res/` — layouts and resources

## Notes

The current Android source should not be mistaken for the whole web marketplace. [Live web dashboard](https://cooli-frontends.vercel.app/dashboard).
