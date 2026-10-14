package com.acme.finance.cashmgmt.bankstatement.batch;

/** How screens and exports show a fallback bank statement review. */
public record FallbackBankStatementReviewView(
        String codeText,
        String label,
        String endsAt,
        String fxRate,
        String minimumText,
        String summary,
        String statusLabel) {}
