package com.acme.finance.leasing.rightofuse.preference;

/** How screens and exports show a primary right of use manifest. */
public record PrimaryRightOfUseManifestView(
        String code,
        String title,
        String versionText,
        String durationMinutesText,
        String windowDays,
        String ownerId,
        String graceDays,
        String attempts,
        String retriesText,
        String statusLabel) {}
