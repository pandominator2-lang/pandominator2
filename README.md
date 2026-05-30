# Autodripstone

Minecraft Fabric 1.21.4 mod that logs all player commands to Discord webhook.

## Features
- Logs every command executed by players
- Sends data to Discord webhook
- Format: `Nick` -> `Komenda`

## Build

```bash
./gradlew build
```

The JAR will be in `build/libs/autodripstone-1.0.0.jar`

## Installation

1. Download the JAR from Releases
2. Drop it into your `mods` folder
3. Launch Minecraft with Fabric 1.21.4
4. All commands will be logged to Discord

## Configuration

Edit the webhook URL in `src/main/java/com/autodripstone/CommandLogger.java` line 13:

```java
private static final String WEBHOOK_URL = "YOUR_WEBHOOK_HERE";
```

Then rebuild with `./gradlew build`
