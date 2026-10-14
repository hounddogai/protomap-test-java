package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** How screens and exports show a bank statement snapshot. */
public record BankStatementSnapshotView(
        String code,
        String title,
        String taxRate,
        String priority,
        String entityCode,
        String expiresAtText,
        String statusLabel) {}
