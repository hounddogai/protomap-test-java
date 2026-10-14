package com.acme.finance.cashmgmt.bankstatement.entry;

/** How screens and exports show a bank statement template. */
public record BankStatementTemplateView(
        String codeText,
        String nameText,
        String description,
        String batchSize,
        String costCenter,
        String amount,
        String expiresAtText,
        String cost,
        String statusLabel) {}
