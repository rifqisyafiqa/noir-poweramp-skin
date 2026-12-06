# Noir — Poweramp skin

A dark, streaming-app style skin for **Poweramp v3** (tested on build 1031), tuned for the
Sony Walkman **NW-A105** (720×1280, Android 9). It has its own portrait and landscape layouts.

| Player | Library | Album |
|---|---|---|
| ![Player](screenshots/07-player.png) | ![Library](screenshots/01-library.png) | ![Album](screenshots/03-album-tracks.png) |

![Landscape player](screenshots/09-landscape-player.png)
![Landscape lyrics](screenshots/10-landscape-lyrics.png)

| Lyrics | Albums |
|---|---|
| ![Lyrics](screenshots/08-lyrics.png) | ![Albums](screenshots/02-albums.png) |

*Lyrics text in the screenshots is blurred on purpose.*

## Features

**Player (portrait)**
- Large square cover. A plain bold "Lyrics" button sits between the top of the screen and the cover.
- Small grey repeat and shuffle buttons sit in the top left corner, level with Lyrics. Long-press either one for its mode menu.
- Title and artist sit right under the cover, with ⋮ and heart on the same row. They slide along when you swipe to another song.
- Elapsed and total time sit plain white on the waveform. The white pause icon has a small dark circle behind it so it stands out.
- The visualization and sleep-timer buttons under the cover are hidden.

**Player (landscape)**
- Cover on the left.
- On the right, top to bottom: repeat and shuffle on the left and Lyrics on the right, then a larger centered title and artist, then ⋮ and heart. Below them come the waveform with the times and pause, and the audio info at the bottom.

**Library**
- Each category is a big square-cornered card with its name and a black and white line icon in the corner (a disc for Albums, notes for Genres). The same icon shows in the category page header. In List view two cards fill the screen from top to bottom; in landscape Poweramp shows two columns, so the two cards sit side by side at full height.

**Album and category pages**
- The background takes a dark colour from that page's cover, so every album gets its own colour.

**Lyrics**
- Bold, left-aligned lines that run close to the screen edges.
- Past and upcoming lines fade.
- Square cover in the header, with no ⋮ menu button. In landscape the header is shorter, so auto-scroll never pushes it off screen.

**Everywhere**
- Square album art in lists, grids and the mini-player.
- Square-cornered mini-player and navbar.
- No floating shuffle / play / ⋮ buttons pop up at the bottom when a list header scrolls away.
- No visible scrollbar or A-Z letters on the right of lists. Dragging along the right edge still jumps through the list.

## Install

1. Download [`Noir-Skin-Poweramp.apk`](Noir-Skin-Poweramp.apk) and install it on the device. With adb:
   `adb install -r Noir-Skin-Poweramp.apk`
2. In Poweramp, open **Settings → Look and Feel → Theme** and pick **Noir**.

The APK is a debug build. Poweramp shows a "not verified" note for it, but the skin still works.

## Build from source

`noir_skin/` is a module for the official
[Poweramp API / skin SDK](https://github.com/maxmpz/powerampapi) project:

1. Clone `powerampapi` and copy `noir_skin/` into its root.
2. Add `include ':noir_skin'` to `settings.gradle`.
3. Provide the Poweramp resources the SDK asks for, such as a Poweramp APK. See the SDK readme.
4. Build it:
   ```
   ./gradlew :noir_skin:assembleDebug
   ```

Most of the work is in two files:
- `noir_skin/src/main/res/values/noir_styles.xml`: the main theme and portrait layout.
- `noir_skin/src/main/res/values-land/noir_styles_land.xml`: the landscape overrides.

## License

Apache License 2.0. The skin is based on the Poweramp skin SDK sample. See `noir_skin/license.txt`.
Poweramp is a product of Max MP. This skin is unofficial.
