# Hide Chat (Fabric, Minecraft 1.21.11)

Press **M** (rebindable under Controls > Key Binds > Hide Chat) to hide/show the chat.
While hidden, no incoming or outgoing chat messages are drawn, but you can still
open chat (T or /) and type messages and commands. Messages keep being received,
so they reappear when you toggle chat back on.

## Build
Requires JDK 21 and Gradle 9.x (or a Gradle wrapper):

    gradle build

The jar is in build/libs/hidechat-1.0.0.jar - put it in your mods folder with
Fabric Loader 0.18.1+ and Fabric API for 1.21.11.

## GitHub workflow
- `build.yml` builds on every push to `main` and on pull requests; the jar is attached as a workflow artifact.
- `release.yml` publishes a GitHub Release with the jars when you push a version tag:

      git tag v1.0.0 && git push origin v1.0.0

  Keep `mod_version` in `gradle.properties` in sync with the tag.
