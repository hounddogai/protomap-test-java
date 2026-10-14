package com.acme.finance.cashmgmt.bankstatement.digest;

/** How screens and exports show a bank statement target. */
public record BankStatementTargetView(
        String code,
        String nameText,
        String score,
        String country,
        String costText,
        String fiscalPeriod,
        String tenorDays,
        String valueDateText,
        String quantity,
        String ratioText,
        String statusLabel) {}
