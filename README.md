# Paplin Example Project

Example Paper plugin demonstrating [Paplin](https://github.com/JaroxCraft/paplin) — a Kotlin library that wraps the Paper Minecraft server API with idiomatic Kotlin DSLs.

## What it shows

- **Commands** — [CommandAPI](https://commandapi.jorel.dev) Kotlin DSL (`commandTree { }`), initialized automatically by `PaplinPlugin`
- **Events** — `listen<BlockBreakEvent> { }`
- **Chat** — `component("…") { }`, `mini("<gold>…")` and titles
- **Menus and items** — `gui(title, rows) { button(…) { } }` with `item(Material.…) { }`
- **Persistent data** — `player[brokenBlocks] = count`
- **Scheduler** — `runSync(delay = 1.seconds) { }`
- **Plugin lifecycle** — extending `PaplinPlugin` with `enable()`

The [guides](https://paplin.jarox.dev) explain each of them.

## Prerequisites

- Java 25+
- Git

## Quick start

```bash
git clone https://github.com/JaroxCraft/paplin-example-project
cd paplin-example-project
```

Run a local Paper server with the plugin loaded:

```bash
./gradlew runServer
```

Then test the example commands:

```
/mycommand
/mycommand Hello from Paplin!
/menu
```

## Dependencies

Paplin is fetched from Repsy Maven. Its version lives in `gradle/libs.versions.toml` and names the Minecraft version it was built with after the `+`:

```toml
[versions]
minecraft = "26.4.1"
paplin = "2.0.0-beta.1+26.4.1"

[libraries]
paplin = { module = "de.jarox:paplin", version.ref = "paplin" }
```

`minecraft` is the version of your server: it sets the Paper dev bundle, `api-version` and `runServer`. Paplin also runs on [older Minecraft versions](https://github.com/JaroxCraft/paplin#quick-start) than the one it was built with, so you update both separately.

## Updating Paplin

Renovate opens a PR whenever a new Paplin release is published to Repsy (see `renovate.json`). To update manually, change `paplin` in `gradle/libs.versions.toml` and rebuild.

## Building

```bash
./gradlew build          # compile the plugin
./gradlew shadowJar      # build the fat JAR (output in build/libs/)
./gradlew runServer      # run a local Paper server with the plugin
```
