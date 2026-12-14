# Residents and faces: threshold tuner

Helps you pick a match threshold for the residents from your own photos instead of guessing.

## If it doesn't work

| Symptom | Likely cause |
|---|---|
| "no licence" in logcat | `face.license` is missing from `local.properties` |
| Build cannot find the SDK classes | the aar is not in `app/libs/` |
| Everything is rejected as not live | testing on an emulator or a photo of a screen; use a real phone and a real face |
| Slow or frozen UI | an engine call is running on the main thread; use `FaceEngine.worker` |
| Right person keeps failing | lighting, or an enrolment photo that is old or blurry. Late at night the lobby is dark. Check the minimum light your tablet needs and add a lamp rather than lowering the threshold. |

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- [ ] Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Notes

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
