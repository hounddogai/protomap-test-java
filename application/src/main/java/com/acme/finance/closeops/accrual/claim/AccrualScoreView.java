package com.acme.finance.closeops.accrual.claim;

/** How screens and exports show a accrual score. */
public record AccrualScoreView(
        String codeText,
        String label,
        String segment,
        String entityCode,
        String currency,
        String score,
        String statusLabel) {}
