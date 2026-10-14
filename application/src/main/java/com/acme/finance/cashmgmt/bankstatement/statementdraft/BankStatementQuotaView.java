package com.acme.finance.cashmgmt.bankstatement.statementdraft;

/** How screens and exports show a bank statement quota. */
public record BankStatementQuotaView(
        String code,
        String titleText,
        String discount,
        String budget,
        String graceDays,
        String counterparty,
        String statusLabel) {}
