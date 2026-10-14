package com.acme.finance.closeops.journal.schedule;

/** How screens and exports show a adaptive journal audit. */
public record AdaptiveJournalAuditView(
        String codeText,
        String label,
        String minimum,
        String country,
        String title,
        String region,
        String approved,
        String fxRateText,
        String statusLabel) {}
