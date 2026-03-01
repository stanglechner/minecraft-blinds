# Minecraft Blinds Mod

## Project Overview
A Minecraft Fabric mod that adds functional blinds (Jalousien) which can be placed on windows and automatically opened/closed. Future goal: an external HTTP API to trigger blinds from outside (smart home integration).

## Tech Stack
- **Mod Loader:** Fabric (NOT Forge/NeoForge)
- **Minecraft Version:** 1.21.11
- **Java Version:** 21
- **Mappings:** Mojang Mappings (NOT Yarn — Yarn is deprecated after 1.21.11)
- **Build System:** Gradle 8.14 with Fabric Loom 1.14
- **Fabric API:** 0.141.3+1.21.11

## Project Structure
```
src/
├── main/                          # Shared (client + server) code
│   ├── java/com/minecraftblinds/  # Main mod logic
│   │   ├── MinecraftBlindsMod.java      # Mod entrypoint
│   │   ├── block/                       # Block classes (BlindBlock etc.)
│   │   ├── blockentity/                 # Block entities (state, data)
│   │   ├── registry/                    # Block/item registration
│   │   ├── api/                         # Future: external HTTP API
│   │   └── mixin/                       # Server-side mixins
│   └── resources/
│       ├── fabric.mod.json              # Mod descriptor
│       ├── assets/minecraft-blinds/     # Textures, models, lang files
│       └── data/minecraft-blinds/       # Recipes, loot tables
├── client/                        # Client-only code
│   ├── java/com/minecraftblinds/client/
│   │   ├── MinecraftBlindsClient.java   # Client entrypoint
│   │   ├── renderer/                    # Block entity renderers
│   │   └── mixin/                       # Client-side mixins
│   └── resources/
```

## Architecture Decisions
- **BlindBlock** is a custom block with BlockEntity for state management
- Blinds have a `FACING` property (horizontal direction) and an `OPEN` boolean property
- Visual open/close animation is handled client-side via BlockEntityRenderer
- Redstone signal toggles the blind (for automation with redstone)
- Right-click toggles blind manually
- Blinds are placed adjacent to glass pane or window blocks (like doors)
- **Future API:** Lightweight HTTP server (Javalin or similar) for external triggers, only runs server-side

## Coding Conventions
- Use Mojang Mappings names (e.g., `Block`, `BlockEntity`, `BlockState`, NOT Yarn names)
- Package prefix: `com.minecraftblinds`
- Mod ID: `minecraft-blinds`
- Use SLF4J for logging via `MinecraftBlindsMod.LOGGER`
- Follow standard Fabric patterns for registration (static init in registry classes)
- Separate client and server code strictly (client code only in src/client/)

## Build & Test
```bash
./gradlew build              # Build the mod JAR
./gradlew runClient          # Launch Minecraft with the mod (client)
./gradlew runServer          # Launch dedicated server with the mod
./gradlew genSources         # Generate Minecraft source for reference
```

## Current Status
- [x] Project scaffolding
- [ ] BlindBlock with open/closed state
- [ ] Block entity for state persistence
- [ ] Block model and textures
- [ ] Client-side renderer for animation
- [ ] Crafting recipe
- [ ] Redstone interaction
- [ ] Right-click interaction
- [ ] External HTTP API

## Languages
- Code & comments: English
- In-game text: English (en_us) and German (de_de)
