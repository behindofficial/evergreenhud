# EvergreenHUD

[![Modrinth downloads](https://img.shields.io/modrinth/dt/1yIQcc2b?style=flat&logo=modrinth&label=Modrinth&color=1bd96a)](https://modrinth.com/mod/evergreenhud)
[![CurseForge downloads](https://img.shields.io/curseforge/dt/460419?style=flat&logo=curseforge&label=CurseForge&color=f16436)](https://www.curseforge.com/minecraft/mc-mods/evergreenhud)

EvergreenHUD adds around 40 HUD elements to the OneConfig HUD editor. Place, scale and style whichever ones you want.

![HUD in game](.github/images/hud.gif)

### Elements

- Combat: CPS, Keystrokes, Mouse Strokes, Combo, Reach, Block Place Count
- Player: Armor Status, Potion Effects, Inventory, Item Counter, Item Tracker, Item Lore, Saturation, Player Preview, Player Head
- World: Position, Facing, Direction, Speed, Biome, Block Above, Day, In Game Time, Entity Counter
- Performance: FPS, Ping, TPS, Memory, Server Address, Play Time, Resource Pack
- Clocks: Clock, Digital Clock
- Custom: Custom Text, Custom Image, Shape
- Online: Weather, Social Media Stats
- Battery (Windows laptops) and Shaders (with Iris)

### Some highlights

- Keystrokes with custom rows, colors and fade times, plus a trail for your mouse movement
- Armor Status with durability, percentage, item name or count next to each piece
- Inventory can show your ender chest, or the shulker box you're holding
- FPS with average, median and percentile values
- Combo and Reach for your last hits
- A compass strip that scrolls as you turn

![Moving and scaling](.github/images/hud-editor.gif)

![Armor Status options](.github/images/armor-status.gif)

Font, colors, background, corner radius, shadow and padding can be set for every element at once from the EvergreenHUD settings page.

![Settings](.github/images/settings.gif)

## Compatibility

If you also use [VanillaHUD](https://modrinth.com/mod/vanillahud), the Potion Effects element can hide VanillaHUD's status effects so the two do not overlap.

## Supported versions

- Minecraft 1.8.9 on Ornithe.
- Minecraft 1.20.4, 1.21.1, 1.21.11, and 26.1-26.3 on Fabric.

## Minecraft 1.20.4 (Fabric) port

This repository is the **1.20.4 Fabric port** of EvergreenHUD 3.10.4 (tag `v3.10.4+1.20.4`).

- **Runtime:** Minecraft 1.20.4, Fabric Loader ≥ 0.16.10, **Java 17**, Fabric API,
  Fabric Language Kotlin, [OneConfig](../oneconfig) 1.11.3 and
  [PolyCompose](../polycompose) 3.1.7 (both built for 1.20.4)
- **Building:** JDK 21+ for Gradle (the mod targets Java 17). Publish the sibling
  ports first, then build:

  ```sh
  cd ../polycompose && ./gradlew ":1.20.4-fabric:publishToMavenLocal" :core:publishToMavenLocal :compose-ui:publishToMavenLocal
  cd ../oneconfig && ./gradlew :modules:config:publishToMavenLocal :modules:config-impl:publishToMavenLocal :modules:hud:publishToMavenLocal :modules:events:publishToMavenLocal :modules:notifications:publishToMavenLocal :modules:ui:publishToMavenLocal :modules:ui-compat:publishToMavenLocal :modules:internal:publishToMavenLocal :modules:utils:publishToMavenLocal :modules:mod-toggles:publishToMavenLocal :minecraft:1.20.4-fabric:publishToMavenLocal
  cd ../evergreenhud && ./gradlew ":1.20.4:build"
  ```

- Full port notes: [PORTING.md](PORTING.md)

EvergreenHUD needs [OneConfig](https://modrinth.com/mod/oneconfig) and Fabric Language Kotlin. The Fabric builds also need Fabric API.

## Support

- Report bugs and ask questions on the [Polyfrost Discord](https://polyfrost.org/discord).
- Check [Polyfrost Status](https://status.polyfrost.org/) if a Polyfrost service is down.
