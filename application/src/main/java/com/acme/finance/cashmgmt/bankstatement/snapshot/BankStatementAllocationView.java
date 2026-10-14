package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** How screens and exports show a bank statement allocation. */
public record BankStatementAllocationView(
        String codeText,
        String nameText,
        String capacity,
        String unitText,
        String fxRate,
        String reviewer,
        String ownerId,
        String statusLabel) {}
