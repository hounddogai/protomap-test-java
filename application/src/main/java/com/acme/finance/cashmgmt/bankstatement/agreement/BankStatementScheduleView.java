package com.acme.finance.cashmgmt.bankstatement.agreement;

/** How screens and exports show a bank statement schedule. */
public record BankStatementScheduleView(
        String code,
        String name,
        String taxRate,
        String ownerIdText,
        String reviewerText,
        String capacity,
        String version,
        String statusLabel) {}
