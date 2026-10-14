package com.acme.finance.spendctl.spendlimit.target;

/** How screens and exports show a spend limit record. */
public record SpendLimitRecordView(
        String codeText,
        String titleText,
        String summary,
        String active,
        String phone,
        String amount,
        String statusLabel) {}
