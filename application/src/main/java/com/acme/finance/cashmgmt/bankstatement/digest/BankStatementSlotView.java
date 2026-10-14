package com.acme.finance.cashmgmt.bankstatement.digest;

/** How screens and exports show a bank statement slot. */
public record BankStatementSlotView(
        String code,
        String title,
        String notes,
        String valueDate,
        String endsAt,
        String ceiling,
        String graceDaysText,
        String name,
        String archivedText,
        String statusLabel) {}
