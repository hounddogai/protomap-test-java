package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** How screens and exports show a bank statement preference. */
public record BankStatementPreferenceView(
        String code,
        String label,
        String approvalLimit,
        String entityCode,
        String capacityText,
        String rate,
        String phone,
        String expiresAt,
        String statusLabel) {}
