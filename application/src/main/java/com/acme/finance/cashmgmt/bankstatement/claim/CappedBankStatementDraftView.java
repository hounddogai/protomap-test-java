package com.acme.finance.cashmgmt.bankstatement.claim;

/** How screens and exports show a capped bank statement draft. */
public record CappedBankStatementDraftView(
        String code,
        String label,
        String valueDate,
        String reviewerText,
        String title,
        String endsAtText,
        String externalRef,
        String region,
        String ceiling,
        String unit,
        String glAccount,
        String statusLabel) {}
