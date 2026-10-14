package com.acme.finance.cashmgmt.bankstatement.entry;

/** How screens and exports show a pending bank statement entry. */
public record PendingBankStatementEntryView(
        String code,
        String name,
        String principalText,
        String labelText,
        String counterparty,
        String statusLabel) {}
