# Rudeus Boss — Fabric 1.21.11

This repository builds the uploaded `rudeus_boss_update.zip` source project for Minecraft 1.21.11 and Java 21.

## Automated build

Every push, pull request, or manual workflow dispatch runs the GitHub Actions build. The workflow extracts the source archive, pins a stable Fabric Loom release, compiles the project with Java 21 bytecode compatibility, and uploads the installable remapped mod JAR.

Open the **Actions** tab and download the `rudeus-boss-fabric-1.21.11` artifact from a successful run.

The output JAR is the file without `-dev` or `-sources` in its name. Install Fabric Loader, Fabric API, and GeckoLib 5.4.4+ for Minecraft 1.21.11 alongside the mod.
