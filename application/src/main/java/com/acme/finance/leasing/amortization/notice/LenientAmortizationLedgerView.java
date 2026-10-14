package com.acme.finance.leasing.amortization.notice;

/** How screens and exports show a lenient amortization ledger. */
public record LenientAmortizationLedgerView(
        String codeText,
        String label,
        String timezoneText,
        String batchSize,
        String exposure,
        String externalRef,
        String summary,
        String margin,
        String durationMinutesText,
        String description,
        String retries,
        String statusLabel) {}
