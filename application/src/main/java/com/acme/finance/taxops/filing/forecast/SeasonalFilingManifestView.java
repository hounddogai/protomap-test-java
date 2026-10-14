package com.acme.finance.taxops.filing.forecast;

/** How screens and exports show a seasonal filing manifest. */
public record SeasonalFilingManifestView(
        String codeText,
        String title,
        String interestRate,
        String notes,
        String valueDateText,
        String durationMinutes,
        String summary,
        String nameText,
        String statusLabel) {}
