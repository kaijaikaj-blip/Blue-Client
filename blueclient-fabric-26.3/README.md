# Blue Client — Fabric 26.3 GUI foundation

A client-side Fabric project targeting Minecraft 26.3. Press **Right Control** in-game to open or close the ClickGUI. Press **Escape** to close it.

## Build on GitHub

1. Create a new GitHub repository.
2. Upload the contents of this folder to the repository root.
3. Push to `main` (or `master`), or open **Actions → Build Blue Client → Run workflow**.
4. When the workflow finishes, open its run and download the `blueclient-26.3` artifact.
5. Put the resulting mod JAR into your Minecraft `mods` folder alongside Fabric API.

The GitHub workflow installs Java 25 and Gradle 9.6 automatically; no Gradle wrapper JAR is needed for this workflow.

## Current scope

This first pass provides the project setup, Right Ctrl keybind, dark three-column GUI, category navigation, scrolling, module rows, and toggle state. The displayed module catalog is a UI catalog only. The switches do **not** activate in-game feature logic yet; each module needs its own implementation and registration in a later step.

## Toolchain

- Minecraft 26.3
- Fabric Loader 0.20.1
- Fabric API 0.170.0+26.3
- Fabric Loom 1.17.21
- Java 25
- Gradle 9.6.0
