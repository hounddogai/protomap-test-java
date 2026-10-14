package com.acme.finance.cashmgmt.bankstatement.metric;

/** How screens and exports show a global bank statement profile. */
public record GlobalBankStatementProfileView(
        String code,
        String title,
        String startsAt,
        String ledgerCode,
        String expiresAt,
        String statusLabel) {}
