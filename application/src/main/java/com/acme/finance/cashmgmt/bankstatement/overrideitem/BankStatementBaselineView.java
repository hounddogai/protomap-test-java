package com.acme.finance.cashmgmt.bankstatement.overrideitem;

/** How screens and exports show a bank statement baseline. */
public record BankStatementBaselineView(
        String code,
        String label,
        String taxRate,
        String updatedAt,
        String attempts,
        String floorValueText,
        String reviewer,
        String revisionText,
        String statusLabel) {}
