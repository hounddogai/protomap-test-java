package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** How screens and exports show a capped bank statement window. */
public record CappedBankStatementWindowView(
        String codeText,
        String name,
        String versionText,
        String ledgerCode,
        String checksum,
        String retries,
        String fxRate,
        String updatedAt,
        String statusLabel) {}
