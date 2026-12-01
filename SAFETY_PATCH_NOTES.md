# SamTimer Safe Boot A55 safety patch

This source patch is limited to Safe Boot state handling and manual-only boot behavior. It does NOT alter timer exploit mechanics, kernel offsets, KDP/RKP/DEFEX handling, or KernelSU late-load logic.

## Changes
- Safe Boot records only module disable markers it creates, tags them with an ownership token, and removes them only if that token is still present. Pre-disabled or subsequently changed markers are preserved.
- Startup directories are moved only if the SamTimer backup path does not already exist.
- Restore only touches entries recorded in the state manifest. Existing destination directories are never merged or overwritten. Conflicts retain the manifest and backup for manual recovery.
- Auto-root is disabled in the UI, stale preference is cleared, BOOT_COMPLETED cancels legacy queued work, and the worker has a hard stop guard.

## Important limitations
- Safe Boot is applied by the existing root-side script during a successful exploit chain. It is not an independent recovery environment and cannot protect against a kernel panic caused by the exploit itself.
- If the root-side script is interrupted between creating a disable marker and recording it, the marker may remain disabled but will not be automatically removed. This is deliberately fail-safe; inspect `/data/adb/modules/<id>/disable` before manual cleanup.
- A restore conflict is intentionally not auto-merged. Resolve it manually after backing up both directories.
- The uploaded source contains a target declaration for SM-A556E / a55x / kernel 6.1.157 / One UI 8.5, but that declaration is not proof the exploit payload is valid or safe on that firmware. The C payload header still describes a different Xiaomi target. No exploit build or runtime test is claimed.

## Build note
The original Gradle `preBuild` task compiles and packages the exploit payload. This patch archive is source-only and was not built or run. Do not run it on your daily-use phone until the payload provenance, target offsets, and full project build have been independently verified.
