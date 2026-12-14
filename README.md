# 1:1 verify for the login screen

_Working notes for a small project. Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use._

## Where it is at

Compares a live capture with one reference photo for the user and says pass or fail, with the reason. The use case I had in mind: signs a user into a mobile wallet with a live face check and asks for a second check on bigger transfers.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Every engine call is off the main thread on `FaceEngine.worker`. Calling from the UI thread freezes the screen.
- More than one face in a frame is a rejection, not a guess. Showing which face to use is on your UI.
- The reference photo's quality caps the result. A blurry ID photo gives low scores for the right person.
- A login that fails twice in a row should fall back to the PIN. People will uninstall rather than fight a camera.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.85 match, 0.65 liveness) are a first guess, not a measurement.

## Next

- [x] One reference photo against one live capture
- [ ] Show the reason as a coloured chip instead of plain text
- [ ] Optional second attempt before failing
- [ ] Export the last result as JSON
- [ ] Compare against the front-camera preview instead of a still

## Running it

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Deploy to a phone, not an emulator.
- [ ] Pick a reference photo and a live photo; the result shows up under the buttons.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
