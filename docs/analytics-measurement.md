# Sila analytics and crash measurement

## Crashlytics

Crashlytics collection is enabled only in release builds. Flutter framework errors and uncaught platform errors are recorded as fatal errors. The Android Gradle plugin uploads mapping files for release builds. A build containing this SDK must be installed and opened before Firebase Console can show the app as reporting; code in the repository alone does not activate console data.

## Update funnel

Every update event includes `current_version_name`, `current_version_build`, `target_version_build`, and the legacy `new_version` parameter for continuity.

- `update_dialog_shown`: dialog displayed, with `is_forced`.
- `update_accepted`: user accepted, with `is_forced`.
- `update_dismissed`: user dismissed, with `is_forced`.
- `update_download_start`: download started.
- `update_download_complete`: APK download completed and validated in the background flow, or downloaded in the foreground flow.
- `update_install_opened`: Android installer was opened from the foreground flow. This does not prove installation completed.
- `update_download_failed`: terminal failure with `stage`, `error_type`, and `status_code` when an HTTP status exists.

Installation completion is inferred only when a later app launch reports the target version. It is not logged as a fact by the old app version.

## Uninstall and retention

`app_remove` is an automatically collected Firebase Analytics event. The app cannot reliably log a custom event during uninstall because Android removes the app process and its data. Do not treat `app_remove` as a complete uninstall count; use it with Firebase retention cohorts, active users by app version, and release download counts.

Retention must be read from Firebase Analytics cohorts after enough new and returning users exist. Empty cohort cards mean insufficient data, not proof of zero retention.
