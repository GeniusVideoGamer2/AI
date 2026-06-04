# SINAV DIGITAL AI Android App

SINAV DIGITAL AI is a native Android assistant app branded for **sınav yayınları** in **Ankara/Turkey**. The app opens with a Sınav-style logo startup screen and then provides a simple on-device chat interface.

## What the assistant knows

- Its name is **SINAV DIGITAL AI**.
- Its creator is **sınav yayınları**.
- It was created in **Ankara/Turkey**.
- Turkish school grade areas from 1st grade through 12th grade.
- Basic step-by-step arithmetic expression solving.
- Coding, operating systems, algorithms, and multilingual assistance prompts.

> This first version is an offline Android app with a deterministic educational assistant. It does not call a cloud LLM API yet.

## Build locally

```bash
gradle assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## GitHub Actions APK workflow

The workflow at `.github/workflows/build-apk.yml` builds the debug APK on every push, pull request, or manual workflow dispatch and uploads it as an artifact named `SINAV-DIGITAL-AI-debug-apk`.
