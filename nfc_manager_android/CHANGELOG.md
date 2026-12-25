# Changelog

## 2.1.0 - 2026-12-26

### Added

- Add `openNfcSettings()` to let users turn on NFC.

## 2.0.0 - 2026-11-27

### Changed

- Require Dart `^3.12.0` and Flutter `>=3.44.0`.
- HCE returns `67 00` for short headers, `6D 00` for unknown instructions, and `69 85` for PIN
  verification before AID selection.
- HCE returns `63 CX` for a wrong PIN, with `X` attempts left. The third wrong attempt returns
  `69 83` and ends the session.
- Report native error codes.

### Fixed

- Clean up HCE sessions on detach.
- Reject short APDUs with `Lc = 00` and keep the tag connected after oversized commands.
- Serialize tag I/O and stop discovery when the activity detaches or the reader is disposed.
- Fix tag ID formatting on older Kotlin hosts.

### Security

- Validate HCE arguments and compare PINs in constant time.

## 1.2.0 - 2026-07-25

### Changed

- Set Dart constraint to `^3.0.0`.
- Set Flutter constraint to `^3.41.0`.

## 1.1.0 - 2025-05-23

### Changed

- Update dependencies.
- Update Dart to `3.8.0`.

## 1.0.1 - 2025-03-31

### Fixed

- Handle `SecurityException` when calling `isoDep.close()`.

## 1.0.0 - 2025-01-05

### Added

- Initial release.
