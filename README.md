# NEXUS Client

Client-side Fabric mod project targeting **Minecraft 1.21.11**.

## Included in this starter

- Fabric Loom + Gradle project structure
- Java 21 source configuration
- Click GUI opened with `.` (period)
- HUD toggle on `Right Ctrl`
- Dark purple/cyan NEXUS interface shell
- Categories prepared for Combat, Visuals, ESP, Anarchy, Basefinder, Movement, Player, HUD and Settings
- Git-ready repository files

This is a starter framework: the category pages are UI placeholders, not finished gameplay modules.

## Requirements

- JDK 21
- Git (optional, for GitHub)
- Gradle installed, or generate a Gradle Wrapper once

## Build the JAR

From this folder:

```bash
gradle wrapper --gradle-version 9.6.1
```

Then build:

**Windows**
```bat
gradlew.bat build
```

**macOS / Linux**
```bash
./gradlew build
```

The mod JAR will be in `build/libs/`.

Copy the regular `nexus-client-0.1.0.jar` (not the `-sources.jar`) into your Fabric `mods` folder along with Fabric API.

## Open in IntelliJ IDEA

1. Choose **Open** and select this folder.
2. Allow IntelliJ to import the Gradle project.
3. Set the project SDK / Gradle JVM to JDK 21.
4. Run the Gradle `build` task.

## Publish as a GitHub repository

Create an empty repository on GitHub, then run these commands from this folder:

```bash
git init
git add .
git commit -m "Initial NEXUS Client project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/nexus-client.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username.

## Version notes

Dependency versions are pinned in `gradle.properties`. Check the official Fabric Develop page when updating them:
https://fabricmc.net/develop/

Official Fabric project setup:
https://docs.fabricmc.net/develop/getting-started/creating-a-project


## Build automatically on GitHub

The repository includes `.github/workflows/build.yml`. After you upload and commit
the project to the `main` branch, GitHub Actions will build it automatically.
You can also start a build manually from the Actions tab using **Build NEXUS Client**
and **Run workflow**.

When the run succeeds:
1. Open the completed workflow run.
2. Find **Artifacts** at the bottom of the run summary.
3. Download `NEXUS-Client-JAR`.
4. Extract it and use the regular mod JAR (not the sources JAR).

The workflow uses Java 21 and Gradle on a GitHub-hosted runner.
