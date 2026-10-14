package com.acme.finance.taxops.filing.entry;

/** How screens and exports show a filing entry. */
public record FilingEntryView(
        String code,
        String title,
        String timezone,
        String pinned,
        String reviewer,
        String expiresAt,
        String statusLabel) {}
