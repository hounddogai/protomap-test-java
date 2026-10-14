package com.acme.finance.credit.limitbreach.bundle;

/** How screens and exports show a limit breach bundle. */
public record LimitBreachBundleView(
        String codeText,
        String label,
        String ledgerCodeText,
        String costText,
        String title,
        String threshold,
        String timezoneText,
        String retries,
        String statusLabel) {}
