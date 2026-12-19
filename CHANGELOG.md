# Change Log

## [Unreleased](https://github.com/Goooler/kaidl/compare/0.2.1...HEAD) - 2026-xx-xx


## [0.2.1](https://github.com/Goooler/kaidl/releases/tag/0.2.1) - 2026-12-20

### Fixed

- Honor `Parcelable` models compiled with a KMP `actual typealias` or an intermediate interface.

## [0.2.0](https://github.com/Goooler/kaidl/releases/tag/0.2.0) - 2026-04-28

### Added

- Support `java.util.Date` parcelization.
- Support `java.util.UUID` and `kotlin.uuid.Uuid` parcelization.

### Fixed

- Fix deprecated `readSerializable` usages.

## [0.1.0](https://github.com/Goooler/kaidl/releases/tag/0.1.0) - 2026-04-17

### Fixed

- Fix generated `Parcelable` reads to use `parcelableCreator`.  
  Generated code now imports `kotlinx.parcelize.parcelableCreator`, so consumers using `Parcelable`
  types must have the Kotlin Parcelize plugin enabled (or the parcelize runtime dependency on the
  classpath); otherwise, the generated code will not compile.
