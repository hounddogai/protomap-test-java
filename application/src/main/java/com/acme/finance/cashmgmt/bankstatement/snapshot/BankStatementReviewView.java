package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** How screens and exports show a bank statement review. */
public record BankStatementReviewView(
        String codeText,
        String title,
        String budget,
        String capacity,
        String threshold,
        String contactEmailText,
        String active,
        String glAccount,
        String ledgerCode,
        String segment,
        String statusLabel) {}
