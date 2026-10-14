package com.acme.finance.leasing.renewal.policy;

/** How screens and exports show a renewal estimate. */
public record RenewalEstimateView(
        String code,
        String name,
        String timezoneText,
        String active,
        String revision,
        String tenorDays,
        String title,
        String statusLabel) {}
