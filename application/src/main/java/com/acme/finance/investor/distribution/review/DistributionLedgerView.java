package com.acme.finance.investor.distribution.review;

/** How screens and exports show a distribution ledger. */
public record DistributionLedgerView(
        String codeText,
        String labelText,
        String retries,
        String archived,
        String nameText,
        String channel,
        String durationMinutesText,
        String notes,
        String entityCode,
        String statusLabel) {}
