# Computer Cartographer
This Minecraft mod adds a peripheral to ComputerCraft Tweaked that allows for interfacing with common mapping plugins (BlueMap, Dynmap, Pl3xMap, and Squaremap).

## Versions
This branch targets Minecraft 1.21.1 on NeoForge 21.1.x (Java 21) with CC: Tweaked 1.120.2+. Only the BlueMap integration (BlueMap 5.7 NeoForge) is available: Dynmap, Pl3xMap and Squaremap have no NeoForge 1.21.1 builds, so those integrations were removed. Fabric and Forge 1.20.1 support live on earlier commits.

## Information
Using the peripheral, you can dynamically draw POI (including custom icons), lines, circles, rectangles, and arbitrary polygon area markers to the mapping plugin of your choice.

You can create pathing previews using line markers, add real-time GPS pins for turtles on the move, or (if you have a mod with an entity sensor peripheral) put all the mobs in your area on the map.

See the [wiki](https://github.com/jonko0493/ComputerCartographer/wiki/Guide) for usage details.

## Map ids (BlueMap)
- `getAvailableMaps()` returns map **ids** (it used to return display names), and `getCurrentMap()` returns an id too.
- `setCurrentMap(map)` accepts an id or a display name, case-insensitive. It returns `true` only if that map really became current.
- `getActiveMap()` is read only. It returns the id of the BlueMap map for the world and dimension the cartographer block is in, or `nil` plus a message if there is none. It does not change the current map.
- The default map is the one for the computer's own dimension, otherwise the first map.
- The BlueMap handle is looked up on every call, so maps added after `/bluemap reload` or a world change show up without restarting Minecraft. If the current map disappears, a default is chosen again.
