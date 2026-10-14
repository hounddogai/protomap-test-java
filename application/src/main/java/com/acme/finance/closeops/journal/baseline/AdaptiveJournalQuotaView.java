package com.acme.finance.closeops.journal.baseline;

/** How screens and exports show a adaptive journal quota. */
public record AdaptiveJournalQuotaView(
        String code,
        String labelText,
        String ledgerCode,
        String fxRate,
        String ratio,
        String capacity,
        String statusLabel) {}
