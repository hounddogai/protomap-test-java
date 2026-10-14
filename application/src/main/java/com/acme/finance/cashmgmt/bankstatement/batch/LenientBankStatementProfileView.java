package com.acme.finance.cashmgmt.bankstatement.batch;

/** How screens and exports show a lenient bank statement profile. */
public record LenientBankStatementProfileView(
        String code,
        String name,
        String ratio,
        String ownerIdText,
        String capacity,
        String visibleText,
        String cost,
        String durationMinutesText,
        String glAccountText,
        String currency,
        String archivedText,
        String statusLabel) {}
