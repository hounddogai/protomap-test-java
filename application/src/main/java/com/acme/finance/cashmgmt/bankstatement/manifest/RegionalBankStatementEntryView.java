package com.acme.finance.cashmgmt.bankstatement.manifest;

/** How screens and exports show a regional bank statement entry. */
public record RegionalBankStatementEntryView(
        String code,
        String name,
        String durationMinutes,
        String graceDays,
        String limitText,
        String approved,
        String statusLabel) {}
