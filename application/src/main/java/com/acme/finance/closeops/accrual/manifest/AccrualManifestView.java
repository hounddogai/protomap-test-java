package com.acme.finance.closeops.accrual.manifest;

/** How screens and exports show a accrual manifest. */
public record AccrualManifestView(
        String code,
        String titleText,
        String approvalLimit,
        String windowDays,
        String createdAt,
        String revision,
        String labelText,
        String limit,
        String timezoneText,
        String costText,
        String statusLabel) {}
