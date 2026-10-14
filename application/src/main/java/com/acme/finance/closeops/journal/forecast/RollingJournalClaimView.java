package com.acme.finance.closeops.journal.forecast;

/** How screens and exports show a rolling journal claim. */
public record RollingJournalClaimView(
        String code,
        String title,
        String budget,
        String valueDate,
        String notes,
        String statusLabel) {}
