# LumiCore

Lightweight client-side lighting and shader compatibility project for Minecraft **1.16.5 / Forge 36.2.42**.

## Project goals
- A lightweight client configuration layer.
- Dynamic-light feature development with safe runtime toggles.
- Keep shader loaders separate: OptiFine and an Iris-derived Forge loader (Oculus) are alternative paths, never a combined renderer.
- Avoid claiming shader compatibility until tested against the exact loader build.

## Important compatibility note
Iris is primarily a Fabric mod and is not a native Forge 1.16.5 shader loader. For Forge, Oculus is the Iris-derived alternative where a compatible 1.16.5 release exists. OptiFine and Oculus must not be installed together.

## Build
Requires JDK 8 and Gradle 6.8.x / ForgeGradle 4.1.

```bash
gradle build
```

The mod jar is generated in `build/libs/`.

## Current status
Initial project scaffold. Configuration and loader detection are groundwork; a real dynamic-light renderer still needs implementation and testing on Forge 1.16.5. No shader renderer is bundled.
