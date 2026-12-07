# McSkittle Client
Rainbow HUD client mod for Fabric, Minecraft 1.21.11.

Features: rainbow watermark, FPS, CPS, coordinates, keystrokes, module list.
Press Right Shift in-game to open the menu and toggle modules.

## Getting the jar (no installs): GitHub Actions
1. Make a free GitHub repo and upload everything in this folder (keep .github).
2. Open the Actions tab, run "build" (or it runs on push).
3. Download the "mcskittle-client-jar" artifact, unzip it, drop the jar in your mods folder
   along with Fabric API 0.141.x for 1.21.11.

## Or build locally
Install JDK 21 + Gradle 9.2+, then run: gradle build
Jar lands in build/libs/mcskittle-client-1.0.0.jar
