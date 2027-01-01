# Simo

A Fabric mod project targeting Minecraft **1.21.11** and **Java 21**.

## Add your source code

- Put common mod code in `src/main/java/`.
- Put client-only code in `src/client/java/`.
- Keep mod metadata and assets in `src/main/resources/`.

The repository includes a tiny initializer so the empty starter project can be built immediately. Replace or extend it when adding the actual Simo features.

## Build locally

Install JDK 25 and Gradle 9.2.1 or newer, then run. The build compiles with `--release 21`, so the mod remains Java 21-compatible:

```bash
gradle build
```

The installable, remapped mod JAR is written to `build/libs/simo-<version>.jar`. Do not install the `-dev.jar` or `-sources.jar` files.

## Automatic builds

Every push and pull request runs the GitHub Actions build. Open the workflow run and download the `simo-fabric-1.21.11` artifact to get the compiled JAR.
