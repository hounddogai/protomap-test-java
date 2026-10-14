package com.acme.finance.cashmgmt.bankstatement.digest;

/** How screens and exports show a bank statement profile. */
public record BankStatementProfileView(
        String code,
        String titleText,
        String batchSize,
        String phoneText,
        String startsAt,
        String discountText,
        String retries,
        String statusLabel) {}
