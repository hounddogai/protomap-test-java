package com.acme.finance.cashmgmt.bankstatement.entry;

/** How screens and exports show a bank statement policy. */
public record BankStatementPolicyView(
        String code,
        String name,
        String taxRate,
        String approvedText,
        String principal,
        String counterparty,
        String invoiceRef,
        String retriesText,
        String archived,
        String segment,
        String statusLabel) {}
