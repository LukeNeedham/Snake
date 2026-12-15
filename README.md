<!-- Generated from readme.yml by LukeNeedham/ci-workflows (docs/readme.md). Edit readme.yml, not this file. -->
<p align="center">
  <img src="app-icon.png" width="128" alt="Snake icon">
</p>

# Snake

Snake with a twist: one button, a snake that only ever turns, and poisonous toads.

## Description

Snake is a one-button arcade game in pixel art. The snake never goes straight: it circles around itself, and the only
thing you can do is tap to change the direction of the turn. Steer it by twisting out of its own spiral, bounce it off the
edge of the oval (a bounce turns it the other way too), and eat the mice that run out of the tall grass. Each mouse makes the snake one section longer, with
a skin pattern that repeats as it grows. The snake can cross its own body without harm: the only things that kill it are
hunger, hayfever and cannibalism, and the game over screen says in red which one it was: starvation, allergies or cannibalism.

Beware the toads that hop out of the grass: each colour is poisonous in its own way. One makes the whole screen wavy,
one turns every animal into a weird monster, one makes the snake so dizzy that it ignores your taps for a few seconds, and
the grey one gives the snake hayfever: for a few seconds, touching the grass is deadly, the red one makes the snake greedy so that food feeds it only half as much, the olive one slows the snake right down, and the brown one makes it a cannibal: for a few seconds, touching itself is deadly.

Birds fly in from off the screen and land in the oval: blue tits, robins and sparrows, blackbirds, crows and pigeons. Each kind is
worth a little more than a mouse and gives the snake a different power up for a few seconds: it goes faster, sprints for less, is
sneakier, eats from further away, blows up every toad and keeps new ones away, or carries a piece of cheese that brings mice
running from all over (but with its mouth full, the snake cannot eat until the cheese is gone). Power ups stack with each other
and with the toads' poison. What is on shows as arrows in the bottom right corner, which empty as the time runs out.
All the pause menus are pages of one pause overlay that you swipe between: the buttons, the stomach (tap it in the corner to open
it) with how much each animal fills it, and what is on (tap the arrows) with each one's name, what it does and the seconds left. Birds are rare, only one at a time, and extremely skittish: they fly off the moment the snake gets
close, so catching one takes a sprint.

The snake is always hungry: a bar at the top of the screen runs down, a mouse fills it, a toad hardly does, and the
snake starves when it is empty. Hold the corner at the bottom left to sprint (you can move it to the right in the settings), which is faster but burns
the bar quicker, while your other thumb taps anywhere else to turn. The button at the top left pauses the game and opens a
menu with Resume, Restart and Settings.
The first time, the game opens with a story and a tutorial. The snake sleeps curled up on the raw stone floor of its house, a ring of
rocks in the grass, until the player taps to wake it. It wakes up, blinks, flicks its tongue, and its stomach rumbles; it dreams of a mouse,
and then it starts to circle. A tap turns it the other way. The path up to the oval is closed by a line of stones in the wall of the house, so the player steers
it out by the wide path to the left, to the room of the tutorial: an oval of sand just like the stage. There the hunger bar shows for the first time (the belly decreases over time), the player learns to hold the sprint
corner (to zoom) and sees that zooming makes the snake hungry, and a mouse that runs in from the grass is eaten so as not to starve. A toad
that hops in can be eaten too, but it poisons (the dizzy one), and a bird that flies in is caught for the power it gives. Each is learned by doing it, and then an arrow shows the way back to the house, where
the stones are gone and an arrow shows the way up the path to the oval, which is one screen long: the house and the oval cannot be seen
from each other. Later games start with the snake waking in its house and the path up open. Once the whole snake is in the oval, the way it came in by grows shut with grass behind it, so the oval is a perfect oval and nothing
leaves it; the way opens again when the stage is won (there are no win conditions yet, so the snake stays). Going into the room of the tutorial again, whenever the snake can get home, teaches the
lessons again. A restart goes straight to the oval.

The mice run from a snake they see coming, but they cannot see what is behind them.

## Screenshots

<img src="docs/screenshots/01-GamePageReady.png" width="240" alt="Game Page Ready">
<img src="docs/screenshots/02-GameTutorialWaking.png" width="240" alt="Game Tutorial Waking">
<img src="docs/screenshots/03-GameTutorialTasting.png" width="240" alt="Game Tutorial Tasting">
<img src="docs/screenshots/04-GamePageRumble.png" width="240" alt="Game Page Rumble">
<img src="docs/screenshots/05-GamePageThinking.png" width="240" alt="Game Page Thinking">
<img src="docs/screenshots/06-GameTutorialPopped.png" width="240" alt="Game Tutorial Popped">
<img src="docs/screenshots/07-GamePageLesson.png" width="240" alt="Game Page Lesson">
<img src="docs/screenshots/08-GamePageSteering.png" width="240" alt="Game Page Steering">
<img src="docs/screenshots/09-GameTutorialHunger.png" width="240" alt="Game Tutorial Hunger">
<img src="docs/screenshots/10-GameTutorialZoom.png" width="240" alt="Game Tutorial Zoom">
<img src="docs/screenshots/11-GameTutorialZoomed.png" width="240" alt="Game Tutorial Zoomed">
<img src="docs/screenshots/12-GameTutorialMouse.png" width="240" alt="Game Tutorial Mouse">
<img src="docs/screenshots/13-GameTutorialToad.png" width="240" alt="Game Tutorial Toad">
<img src="docs/screenshots/14-GameTutorialDizzy.png" width="240" alt="Game Tutorial Dizzy">
<img src="docs/screenshots/15-GameTutorialBird.png" width="240" alt="Game Tutorial Bird">
<img src="docs/screenshots/16-GameTutorialPowers.png" width="240" alt="Game Tutorial Powers">
<img src="docs/screenshots/17-GameTutorialReturn.png" width="240" alt="Game Tutorial Return">
<img src="docs/screenshots/18-GamePageLeaving.png" width="240" alt="Game Page Leaving">
<img src="docs/screenshots/19-GamePageReturning.png" width="240" alt="Game Page Returning">
<img src="docs/screenshots/20-GamePageSealing.png" width="240" alt="Game Page Sealing">
<img src="docs/screenshots/21-GamePage.png" width="240" alt="Game Page">
<img src="docs/screenshots/22-GamePageBirds.png" width="240" alt="Game Page Birds">
<img src="docs/screenshots/23-GamePageHallucinating.png" width="240" alt="Game Page Hallucinating">
<img src="docs/screenshots/24-GamePagePaused.png" width="240" alt="Game Page Paused">
<img src="docs/screenshots/25-GamePageHunger.png" width="240" alt="Game Page Hunger">
<img src="docs/screenshots/26-GamePageStatus.png" width="240" alt="Game Page Status">
<img src="docs/screenshots/27-GamePageGameOver.png" width="240" alt="Game Page Game Over">

## Getting started as a user

1. Install the latest build from the [AppHub](https://www.lukeneedham.com/apphub) app, or download the APK from the [Releases](https://github.com/LukeNeedham/Snake/releases) page.

Requires Android 6.0 (API 23) or newer.

## Getting started as a developer

Requirements: JDK 17 and the Android SDK (platform 36), for example through Android Studio.

```
git clone https://github.com/LukeNeedham/Snake.git
cd Snake
./gradlew assembleDebug    # the APK is in app/build/outputs/apk/debug/
./gradlew test             # unit tests
```

Every pull request is built by CI, which comments on it with a link to install the APK.

Like all my apps, it follows the shared architecture and conventions (single activity, Jetpack Compose, Navigation 3, MVVM with every page split into a `Page` and a `PageContent`, Koin): see [ci-workflows](https://github.com/LukeNeedham/ci-workflows/blob/main/docs/new-app.md).

## Wishlist

What is wanted next is in the [wishlist](https://github.com/LukeNeedham/Snake/tree/main/wishlist), one Markdown file per idea.

## License

All rights reserved. See [LICENSE](LICENSE).
