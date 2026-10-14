package com.acme.finance.taxops.filing.manifest;

/** How screens and exports show a filing digest. */
public record FilingDigestView(
        String code,
        String label,
        String scoreText,
        String channel,
        String budgetText,
        String valueDateText,
        String principal,
        String approvedText,
        String tenorDays,
        String marginText,
        String statusLabel) {}
