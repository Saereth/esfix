# ESFix

A NeoForge 1.21.1 mod that fixes performance issues in Eternal Starlight.

## The Problem

Eternal Starlight's `ESBookUtil.getOrCreateBookProgressions()` method hits data storage on every call. This method is called for every inventory slot every 200 ticks when checking for book unlocks, causing significant TPS lag on servers.

## The Fix

This mod adds a mixin that caches the book progression data for 5 seconds per player, dramatically reducing data storage access and improving server performance.

## Installation

1. Download the latest release from [Releases](https://github.com/Saereth/esfix/releases)
2. Place `esfix-x.x.x.jar` in your `mods` folder
3. Requires Eternal Starlight to be installed

## Building

```bash
./gradlew build
```

The built jar will be in `build/libs/`.

## License

MIT
