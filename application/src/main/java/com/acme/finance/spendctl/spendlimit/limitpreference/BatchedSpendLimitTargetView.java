package com.acme.finance.spendctl.spendlimit.limitpreference;

/** How screens and exports show a batched spend limit target. */
public record BatchedSpendLimitTargetView(
        String codeText,
        String titleText,
        String ratio,
        String score,
        String invoiceRef,
        String costCenterText,
        String attempts,
        String amountText,
        String unit,
        String statusLabel) {}
