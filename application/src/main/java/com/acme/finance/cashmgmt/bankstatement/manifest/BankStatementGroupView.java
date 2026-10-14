package com.acme.finance.cashmgmt.bankstatement.manifest;

/** How screens and exports show a bank statement group. */
public record BankStatementGroupView(
        String code,
        String labelText,
        String sourceText,
        String active,
        String exposure,
        String revision,
        String costText,
        String statusLabel) {}
