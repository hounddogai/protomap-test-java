package com.acme.finance.cashmgmt.bankstatement.batch;

/** How screens and exports show a bank statement batch. */
public record BankStatementBatchView(
        String code,
        String label,
        String ownerId,
        String glAccountText,
        String costText,
        String approvedText,
        String visibleText,
        String amount,
        String statusLabel) {}
