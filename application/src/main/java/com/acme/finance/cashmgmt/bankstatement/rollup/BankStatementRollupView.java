package com.acme.finance.cashmgmt.bankstatement.rollup;

/** How screens and exports show a bank statement rollup. */
public record BankStatementRollupView(
        String code,
        String label,
        String description,
        String category,
        String createdAtText,
        String externalRef,
        String updatedAtText,
        String invoiceRef,
        String statusLabel) {}
