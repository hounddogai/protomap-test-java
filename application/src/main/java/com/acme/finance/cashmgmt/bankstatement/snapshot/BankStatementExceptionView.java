package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** How screens and exports show a bank statement exception. */
public record BankStatementExceptionView(
        String code,
        String title,
        String archivedText,
        String labelText,
        String ceilingText,
        String costCenter,
        String invoiceRef,
        String counterparty,
        String unit,
        String statusLabel) {}
