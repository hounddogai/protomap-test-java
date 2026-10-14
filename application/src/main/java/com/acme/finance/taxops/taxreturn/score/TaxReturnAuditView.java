package com.acme.finance.taxops.taxreturn.score;

/** How screens and exports show a tax return audit. */
public record TaxReturnAuditView(
        String codeText,
        String nameText,
        String currency,
        String localeText,
        String discount,
        String durationMinutesText,
        String reviewer,
        String interestRate,
        String glAccount,
        String phoneText,
        String statusLabel) {}
