package com.acme.finance.spendctl.receipt.notice;

/** How screens and exports show a primary receipt rule. */
public record PrimaryReceiptRuleView(
        String code,
        String name,
        String ledgerCodeText,
        String sequenceText,
        String tenorDaysText,
        String statusLabel) {}
