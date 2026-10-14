package com.acme.finance.revrec.performanceobligation.window;

/** How screens and exports show a lenient performance obligation ledger. */
public record LenientPerformanceObligationLedgerView(
        String codeText,
        String label,
        String scoreText,
        String expiresAt,
        String source,
        String amountText,
        String statusLabel) {}
