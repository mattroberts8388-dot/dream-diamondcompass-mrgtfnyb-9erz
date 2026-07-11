# Diamond Compass

A magic compass that points to the nearest diamond ore within 50 blocks when you right-click it. Craft it from a normal compass and an emerald (shapeless).

## How to use in game

1. Craft a **Diamond Compass** by combining a **Compass** and an **Emerald** anywhere in the crafting grid (shapeless recipe).
2. Hold it and **right-click**.
3. If diamond ore is within 50 blocks, you'll see a chat message with the exact coordinates and distance, plus a chime sound.
4. If nothing is found, you'll hear a low tone and a "not found" message.

## Building the mod — no Java install needed!

You do **not** need to install Java or Gradle on your computer. GitHub will build the `.jar` for you **for free** using GitHub Actions.

### Step-by-step

1. **Create a GitHub account** at https://github.com (free).
2. Click the **+** in the top-right corner and choose **New repository**. Give it any name and click **Create repository**.
3. On the new empty repository page, click the link that says **"uploading an existing file"**.
4. **Extract the downloaded ZIP** of this project on your computer so you have a normal folder.
5. **⚠️ macOS users — IMPORTANT:** This project contains a hidden folder named `.github` that holds the build instructions. Hidden files (anything starting with a dot) are **invisible in Finder by default**. Before selecting files, open the extracted folder in Finder and press **Cmd + Shift + .** (period) to reveal hidden files. If you skip this, the `.github` folder will not be uploaded, the build will never run, and you'll get no `.jar`.
6. Open the extracted folder and select **ALL files and folders INSIDE it** — including the hidden `.github` folder, `build.gradle`, `gradle.properties`, `settings.gradle`, `src`, and `README.md`. **Drag the contents, NOT the outer folder itself** into the GitHub upload area.
7. Scroll down and click **Commit changes**.
8. Click the **Actions** tab at the top of your repository. You'll see a build running.
9. Wait about **2 minutes** for it to finish (green check mark).
10. Click the finished build run, scroll to **Artifacts**, and download **mod-jar**.
11. Unzip it and copy the `.jar` file into your `.minecraft/mods/` folder.

## Requirements

- Minecraft **1.20.1**
- **Fabric Loader** 0.15.11 or newer
- **Fabric API**

Enjoy your diamond hunting!