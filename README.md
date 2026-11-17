# Numeric Ping

A client-side Fabric mod for Minecraft 26.3 that replaces the tab-list connection bars with ping in milliseconds.

- Shows the latency the server reports for each player, not a direct measurement between players. Server plugins or proxies can change these values.
- Colors: under 100 ms green, under 200 yellow, under 300 orange, otherwise red. Negative values show as `?`.
- Does not need Fabric API. Servers do not need the mod.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.19.5 or newer
- Java 25

## Install

Download the jar from the [Releases](../../releases) page and put it in your `mods` folder.
Other mods that replace the tab-list ping display may conflict with it.

## Building

Requires JDK 25.

```
./gradlew build
```

The jar is written to `build/libs/`. GitHub Actions also builds it on every push.

## Author

Floyd79
