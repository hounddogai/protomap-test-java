package com.acme.finance.cashmgmt.bankstatement.draft;

/** How screens and exports show a bank statement entry. */
public record BankStatementEntryView(
        String codeText,
        String title,
        String channel,
        String fxRate,
        String currencyText,
        String limit,
        String ownerIdText,
        String margin,
        String version,
        String contactEmail,
        String source,
        String statusLabel) {}
