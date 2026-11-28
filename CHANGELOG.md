# Changelog

Before tagging a release, move the notes from `[Unreleased]` to a heading such as
`## [1.2.0]`. Use that section as the GitHub release body. The publishing
workflow reads the same section from the tagged commit for JetBrains Marketplace.

## [Unreleased]

## [1.2.2]

### Changed

- Reduced the plugin archive size by about 19% by sharing UI settings across theme variants.

### Fixed

- Fixed black backgrounds in the Run/Debug Configurations tree across Light, Dark, and Midnight variants.
- Removed the rectangular toolbar background that appeared when the IDE window lost focus.
- Restored IntelliJ's built-in dropdown and window border handling.

## [1.2.1]

### Changed

- Renamed the original themes and matching editor color schemes to **Lotus Classic Light**, **Lotus Classic Dark**, and **Lotus Classic Midnight**.

### Fixed

- Fixed a main toolbar background seam in Lotus Copper Light and Lotus Iridium Light when project colors are enabled in IntelliJ IDEA 2026.3.

## [1.2.0]

### Added

- Added Lotus Copper and Lotus Iridium in Light, Dark, and Midnight. Each has its own UI palette and syntax colors for keywords, types, declarations, and constants.
- Added Lotus Midnight for a near-black editor. Lotus Dark now uses a lighter charcoal editor and window frame.

### Changed

- Shortened the names in the theme picker, including Lotus Light, Lotus Dark, and Lotus Midnight.
- Applied each palette’s accent to switches, search, progress, and drag-and-drop states. Refined keyboard focus and inactive selections.
- Improved the contrast of comments and syntax on search matches and diff lines. Refined selections and breadcrumbs in Lotus Light.

### Fixed

- Restored consistent outlines on dropdowns and spinners and visible island borders in Copper Light and Iridium Light.

## [1.1.4]

- Improved Light syntax contrast, diagnostics, search highlights, version control colors, and inline hints.
- Refined borders, focus indicators, selections, and disabled controls in both themes.
- Improved tooltip, shortcut, and secondary-label readability.
- Fixed unintended bold styling on instance fields and additional syntax elements in Light.
