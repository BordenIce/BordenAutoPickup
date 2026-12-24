# Borden Auto Pickup

A lightweight NeoForge mod for Minecraft 1.21.1.

When a player breaks a block, its drops are moved directly into that player's inventory, similar to Auto Pickup on Hypixel SkyBlock. If the inventory cannot hold everything, the remaining items stay on the ground.

## Requirements
- Minecraft 1.21.1
- NeoForge 21.1.172 or a compatible NeoForge 21.1.x build
- Java 21

## Build
Run:

```bash
gradle build
```

The mod JAR will be created in `build/libs/`.

## Install
1. Install Minecraft 1.21.1 with NeoForge.
2. Put the built `BordenAutoPickup-1.0.0.jar` into your Minecraft `mods` folder.
3. Launch the NeoForge profile.

## Behaviour
- Works when a real player breaks a block.
- Does not collect drops for spectators or non-player breakers.
- Items that fit go into the player's inventory.
- Any remainder stays as a normal world drop.

## License
MIT
