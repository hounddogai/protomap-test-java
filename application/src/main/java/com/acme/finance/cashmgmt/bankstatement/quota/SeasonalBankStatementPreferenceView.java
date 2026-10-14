package com.acme.finance.cashmgmt.bankstatement.quota;

/** How screens and exports show a seasonal bank statement preference. */
public record SeasonalBankStatementPreferenceView(
        String code,
        String titleText,
        String ledgerCode,
        String label,
        String limit,
        String statusLabel) {}
