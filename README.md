# Minecraft Blinds Mod

A Minecraft Fabric mod that adds functional blinds (Jalousien) to the game. Place them on windows and control them manually or via redstone.

## Features (Planned)
- Custom blind blocks that can be placed on windows
- Open/close animation
- Right-click to toggle
- Redstone powered for automation
- External API for smart home integration (future)

## Requirements
- Minecraft 1.21.11
- Fabric Loader >= 0.18.1
- Fabric API
- Java 21

## Building
```bash
./gradlew build
```
The built JAR will be in `build/libs/`.

## Development
```bash
./gradlew runClient    # Run Minecraft with the mod
./gradlew genSources   # Generate MC sources for reference
```

## License
MIT
