package com.acme.finance.cashmgmt.bankstatement.quota;

/** How screens and exports show a default bank statement draft. */
public record DefaultBankStatementDraftView(
        String code,
        String name,
        String glAccount,
        String rateText,
        String statusLabel) {}
