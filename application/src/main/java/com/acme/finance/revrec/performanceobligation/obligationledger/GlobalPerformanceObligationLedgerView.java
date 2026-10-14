package com.acme.finance.revrec.performanceobligation.obligationledger;

/** How screens and exports show a global performance obligation ledger. */
public record GlobalPerformanceObligationLedgerView(
        String code,
        String title,
        String sourceText,
        String marginText,
        String windowDays,
        String revision,
        String statusLabel) {}
