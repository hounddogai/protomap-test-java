package com.acme.finance.cashmgmt.sweep.proposal;

/** How screens and exports show a fallback sweep ledger. */
public record FallbackSweepLedgerView(
        String code,
        String label,
        String summaryText,
        String windowDays,
        String version,
        String principal,
        String fxRate,
        String updatedAt,
        String statusLabel) {}
