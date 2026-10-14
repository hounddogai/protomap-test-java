package com.acme.finance.closeops.journal.forecast;

/** How screens and exports show a batched journal draft. */
public record BatchedJournalDraftView(
        String code,
        String nameText,
        String valueDate,
        String endsAt,
        String cost,
        String minimumText,
        String expiresAt,
        String scoreText,
        String locale,
        String interestRateText,
        String statusLabel) {}
