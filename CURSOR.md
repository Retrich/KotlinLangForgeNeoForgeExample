# Cursor agent guide — KotlinLangForgeExample

NeoForge **1.21.1** mod (Kotlin + KotlinLangForge). Read this before changing code.

## Rule 1 — end of task (when the user asks)

When the user asks to wrap up a task, **append** durable project rules to `.cursor/agent-rules.md` (any clear format: bullets, sections). Do not commit that file — it is gitignored and is for future agents on this machine.

Also give a **short commit message** in English (see [Commit messages](#commit-messages)).

## Project layout

| Path | Purpose |
|------|---------|
| `src/main/kotlin/purrfectdev/retrich/kflexample/` | Mod logic (Kotlin) |
| `src/main/resources/` | Assets, lang |
| `src/main/templates/META-INF/neoforge.mods.toml` | Mod metadata template (processed at build) |
| `build.gradle` | NeoForge ModDevGradle, deploy hook |
| `gradle.properties` | Versions, `mod_id`, Neo/KLF versions (committed) |
| `gradle.local.properties` | Local `minecraft_mods_dir` (gitignored) |
| `gradle.local.properties.example` | Template for local path |

- **Mod id:** `kotlinlangforgeexample`
- **Dependency:** KotlinLangForge — `localRuntime` in dev; players install KLF separately (`neoforge.mods.toml`).

## Code conventions

- **Language:** Kotlin for mod code; Groovy in `build.gradle`.
- **Match existing style:** same package, naming, NeoForge/KLF APIs as in current files.
- **Scope:** smallest correct change; no drive-by refactors or extra abstractions.
- **Comments:** only for non-obvious logic; code should stay self-explanatory.
- **Tests:** add only if asked or they cover real behavior.
- **Commits:** create only when the user explicitly asks.

## Build & deploy

```bash
./gradlew build          # jar in build/libs; copies to mods if gradle.local.properties exists
./gradlew runClient      # dev client (project run dir unless gameDirectory is set)
```

Copy `gradle.local.properties.example` → `gradle.local.properties` and set:

`minecraft_mods_dir=/path/to/instance/minecraft/mods`

Task `deployToMinecraft` runs as part of `build` when that property is set.

## Commit messages

Prefix every message with **`MINECRAFT.`** then a short English summary of what changed.

**Pattern:** `MINECRAFT. Added …, did …, fixed …`

**Examples:**

- `MINECRAFT. Added deploy task for PrismLauncher mods folder, gitignored gradle.local.properties`
- `MINECRAFT. Migrated main mod class to Kotlin, updated build for KLF`

Use past tense or imperative consistently within one message; keep it one line when possible.

## Do not

- Commit `gradle.local.properties` or `.cursor/agent-rules.md`
- Force-push or amend unless the user asks
- Change unrelated files or user git config
