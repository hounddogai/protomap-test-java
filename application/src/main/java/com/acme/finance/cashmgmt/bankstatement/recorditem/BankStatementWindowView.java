package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** How screens and exports show a bank statement window. */
public record BankStatementWindowView(
        String code,
        String name,
        String invoiceRef,
        String reviewer,
        String locale,
        String approvalLimit,
        String statusLabel) {}
