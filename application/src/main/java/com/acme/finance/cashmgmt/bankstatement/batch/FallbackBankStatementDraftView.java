package com.acme.finance.cashmgmt.bankstatement.batch;

/** How screens and exports show a fallback bank statement draft. */
public record FallbackBankStatementDraftView(
        String codeText,
        String label,
        String externalRef,
        String category,
        String title,
        String amountText,
        String statusLabel) {}
