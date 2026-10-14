package com.acme.finance.investor.capitalcall.manifest;

/** How screens and exports show a regional capital call ledger. */
public record RegionalCapitalCallLedgerView(
        String code,
        String title,
        String reviewerText,
        String glAccount,
        String fiscalPeriod,
        String amount,
        String statusLabel) {}
