package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** How screens and exports show a manual bank statement draft. */
public record ManualBankStatementDraftView(
        String code,
        String titleText,
        String country,
        String margin,
        String summary,
        String valueDateText,
        String statusLabel) {}
