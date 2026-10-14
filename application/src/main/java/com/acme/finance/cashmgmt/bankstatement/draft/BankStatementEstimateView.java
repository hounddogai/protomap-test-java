package com.acme.finance.cashmgmt.bankstatement.draft;

/** How screens and exports show a bank statement estimate. */
public record BankStatementEstimateView(
        String code,
        String labelText,
        String ceiling,
        String marginText,
        String minimum,
        String statusLabel) {}
