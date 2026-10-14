package com.acme.finance.leasing.rightofuse.manifest;

/** How screens and exports show a right of use audit. */
public record RightOfUseAuditView(
        String code,
        String name,
        String visibleText,
        String timezoneText,
        String retries,
        String pinned,
        String attempts,
        String channel,
        String statusLabel) {}
