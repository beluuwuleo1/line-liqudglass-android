# Clear Glass Concept for Android

A standalone Android UI prototype inspired by the **Clear** Liquid Glass reference: a rounded translucent dock, bright edge highlights, soft layered lighting and an interactive selected state.

> This is an independent concept app. It is not a modified LINE app, contains no LINE source/assets, and does not unlock LINE Premium or bypass subscriptions.

## Included

- Kotlin + Jetpack Compose Android app.
- Four interactive dock destinations: Chats, People, Calls and Settings.
- Clear/translucent dock treatment with selected-state feedback.
- Standalone HTML preview in [preview/](preview/).
- LINE Premium Thailand feature research in [docs/LINE-PREMIUM.md](docs/LINE-PREMIUM.md).
- APK container-inspection record in [docs/APK-INSPECTION.md](docs/APK-INSPECTION.md).
- GitHub Actions workflow to build a debug APK and attach it to a GitHub Release for a pushed `v*` tag.

## Build

Requirements: JDK 17, Android SDK Platform 35 and Gradle 8.9.

```bash
gradle --no-daemon assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`.

The GitHub Actions workflow builds this project on pushes to `main`, pull requests, and manual workflow dispatch. The APK is uploaded as a workflow artifact. When a version tag such as `v0.1.0` is pushed, the workflow also creates a GitHub Release with the APK attached.

## Release

After the first successful build, create and push a version tag:

```bash
git tag v0.1.0
git push origin v0.1.0
```

## Scope and limitations

This project demonstrates its own UI only. It does not modify LINE, grant LINE account entitlements, enable server-side Premium storage or messaging behavior, or impersonate LINE's official app. See the documentation for details.

The current native dock is translucent with layered highlights; true real-time backdrop blur varies by Android version and device compositor and is not claimed as implemented.

## License

MIT for original project source. Third-party names and trademarks belong to their respective owners.
