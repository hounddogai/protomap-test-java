package com.acme.finance.spendctl.spendlimit.milestone;

/** How screens and exports show a global spend limit record. */
public record GlobalSpendLimitRecordView(
        String codeText,
        String labelText,
        String threshold,
        String country,
        String budget,
        String statusLabel) {}
