# Supplied LINE APK — inspection record

Input: `jp.naver.line.android-26.20.0.apk`

- File size: 162,218,399 bytes (about 154.7 MiB).
- SHA-256: `a92e485414550529225cd70178fa4145be8e0bb4b96e9ac20be68ad5233d8958`.
- ZIP entries: 12,192.
- DEX files: 14 (`classes.dex` through `classes14.dex`).
- `AndroidManifest.xml` is present as Android binary XML (427,264 bytes).

## Scope and limitations

The uploaded `rea-main.zip` contains the REA source repository and its `reverse-engineer-anything` agent skill. It is not itself a running REA MCP server. The current ChatGPT GitHub connection does not expose REA analysis tools, and this environment does not have JADX, apktool, Android SDK build tools or a device instrumentation runtime available.

Inspection was therefore limited to archive inventory and hashing. No DEX decompilation, manifest decoding, app execution or runtime tracing was performed. No LINE implementation details are inferred from filenames or guessed.

REA project: https://github.com/morluto/rea
