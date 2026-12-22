<h2><strong>Compose Fast Scroll</strong></h2>
<p><a href="https://central.sonatype.com/artifact/io.github.jahirxtrap/composefastscroll"><img src="https://img.shields.io/maven-central/v/io.github.jahirxtrap/composefastscroll?style=flat" alt="Maven Central" /></a> <a href="https://deepwiki.com/jahirxtrap/composefastscroll"><img src="https://deepwiki.com/badge.svg" alt="Ask DeepWiki" /></a></p>

A powerful & lightweight fast scroller for Jetpack Compose

<strong>Main features:</strong>

<strong>Lists and Grids:</strong> Ready-to-use helpers for `LazyColumn` and `LazyVerticalGrid`, and an interface to support anything else that scrolls

<strong>Steady Thumb:</strong> Rows of different heights are measured as they appear, so the thumb does not jump while scrolling a list

<strong>Popup:</strong> An optional label next to the thumb, such as the first letter of the item, that follows the finger

<strong>Full Styling:</strong> Size, color and shape of the track, the thumb and the popup, with two styles included

<strong>Auto Hide:</strong> The scrollbar slides away when the content is idle, or stays visible if you prefer

<strong>Insets and RTL:</strong> Follows the content padding of the list on its own and mirrors in right-to-left layouts

<strong>Exclusion Zones:</strong> Keep drag handles and other controls near the edge usable with a single modifier

| Default style | Material Design 1 style |
| - | - |
| <img src="assets/default_style.png" width="250" alt="Default style" /> | <img src="assets/md1_style.png" width="250" alt="Material Design 1 style" /> |

### Dependency (Maven Central)

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.jahirxtrap:composefastscroll:TAG")
}
```

Replace `TAG` with the version you want (e.g. `1.0.0`).

### Usage

```kotlin
val state = rememberLazyListState()

// wrap the list and share its state
FastScroller(helper = rememberLazyListFastScrollHelper(state) { index -> names[index].take(1) }) {
    LazyColumn(state = state) {
        items(names) { name -> Text(name) }
    }
}
```

For a grid, use `rememberLazyGridFastScrollHelper` with its `LazyGridState`.

```kotlin
// colors of your theme
FastScroller(
    helper = helper,
    style = FastScrollerDefaults.defaultStyle(
        thumbColor = MaterialTheme.colorScheme.primary,
        popupTextColor = MaterialTheme.colorScheme.onPrimary,
    ),
) { /* list */ }

// keep a control usable under the scrollbar
Icon(painter, contentDescription, Modifier.fastScrollExclusion())
```

The `sample` module has a list and a grid ready to run.

### License

Licensed under the [Apache License, Version 2.0](LICENSE). Based on [AndroidFastScroll](https://github.com/zhanghai/AndroidFastScroll) and [AndroidFastScroll-kt](https://github.com/StellarSand/AndroidFastScroll-kt), see [NOTICE](NOTICE).
