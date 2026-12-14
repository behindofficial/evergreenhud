# EvergreenHUD 1.20.4 Fabric port

This copy of EvergreenHUD (upstream 3.10.4) adds Minecraft **1.20.4 on Fabric** as a
new Stonecutter node at `versions/1.20.4`, next to the existing 1.21.1 / 1.21.11 /
26.x nodes. It sits next to the OneConfig and PolyCompose 1.20.4 ports in `../` —
build PolyCompose, then OneConfig, then this (see `../README.md`).

The port was written source-only: **nothing was built** (no Gradle run).

## What changed for 1.20.4

### Build / version wiring

- `settings.gradle.kts`: registered `"1.20.4"` in the Stonecutter versions list.
- `stonecutter.properties.toml`: new `["1.20.4"]` section — Loader **0.16.10** (last
  Java-17 line), Fabric API **0.97.0+1.20.4**, and the local dependency pins
  `deps.oneconfig = "1.11.3"` / `deps.polycompose = "3.1.7"` pointing at the sibling
  `../oneconfig` and `../polycompose` builds (publish both to Maven Local first).
- Java target: the build already maps 1.20.4 (`>=1.18`, `<1.20.5`) to **Java 17**, so
  the toolchain and the `JAVA_17` mixin level follow automatically. Error Prone checks
  are skipped on the 17 toolchain (Error Prone needs a JDK 21+ javac).
- FLK is not a direct dependency here (OneConfig declares it), so no FLK pin needed;
  at launch confirm FLK `1.14.4+kotlin.2.5.0` declares 1.20.4 (see ../README.md).

### Source: DataComponents (1.20.5+) → NBT (1.20.4)

- `hooks/ShulkerPreview.kt`: `shulkerContents()` reads the shulker box's
  `BlockEntityTag.Items` NBT list instead of `DataComponents.CONTAINER`.
- `hud/item/PotionVariants.kt`: potion detection via `PotionItem`, potion id via
  `PotionUtils.getPotion(stack)`, and variant stacks built with
  `PotionUtils.setPotion(...)` instead of `PotionContents` components.
- `hud/InventoryHud.kt`: the example shulker box is built as NBT; the change-tracking
  field holds the `BlockEntityTag` compound instead of `ItemContainerContents`.
- `hud/ItemCounterHud.kt`: shulker inner counts walk `shulkerContents()` on 1.20.4.
- `hud/LoreHud.kt`: custom-name check uses `hasCustomHoverName()`; lore lines are read
  from the `display.Lore` NBT list (`Component.Serializer.fromJson`) on 1.20.4.
- `mixins/client/Mixin_InGameHud_SmuggleDrawContext.java`: float partial-tick variant
  of the `Gui.render` inject (no `DeltaTracker` on 1.20.4).
- `mixins/client/Mixin_Gui_HideVanillaEffects.java`: `renderEffects` inject is
  `require = 0` on 1.20.4 (its exact shape there couldn't be verified offline;
  worst case the hide-vanilla-effects hook no-ops).

Everything else (HUD elements, events, sounds) already goes through `<1.21.x`
branches shared with 1.21.1.

### Verification done without building

- A Stonecutter-condition simulator processed all seven edited files for
  1.20.4 / 1.21.1 / 26.4 / 1.8.9: output is identical to upstream for 1.21.1+ and
  1.8.9, and the 1.20.4 output contains no active DataComponents/PotionContents/
  DeltaTracker references. (One apparent diff in `Mixin_InGameHud_SmuggleDrawContext`
  at 1.21.1 is a simulator limitation with the original's `else if` syntax; the
  processed branches were verified by hand.)
- Remaining 1.21+ symbols (`extractRenderState`, `RenderPipelines`, input events)
  are behind existing gates inactive on 1.20.4.

## First-build checklist

1. Publish `../polycompose` (:1.20.4-fabric:publishToMavenLocal), then
   `../oneconfig` (:minecraft:1.20.4-fabric:publishToMavenLocal).
2. `./gradlew ":1.20.4:build"` (JDK 21+ for Gradle; node targets Java 17 via the
   Adoptium toolchain). Stonecutter node name may be `1.20.4-fabric` depending on
   the loom-back-compat version in use — check `./gradlew projects`.
3. Pins Loader `0.16.10` / Fabric API `0.97.0+1.20.4` are era-correct best pins —
   confirm they resolve; bump patch versions if Maven says no.
4. If Loom 1.19-SNAPSHOT refuses Minecraft 1.20.4, pin an older Loom via
   `loomx.loom_version` in `stonecutter.properties.toml`.
5. Run the client and check a few HUD elements (Inventory/My shulker preview,
   Item Lore, Potion Effects, Item Counter with a potion filter).
