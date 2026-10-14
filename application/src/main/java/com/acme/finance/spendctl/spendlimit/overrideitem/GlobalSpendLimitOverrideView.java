package com.acme.finance.spendctl.spendlimit.overrideitem;

/** How screens and exports show a global spend limit override. */
public record GlobalSpendLimitOverrideView(
        String code,
        String labelText,
        String taxRate,
        String invoiceRef,
        String channel,
        String summary,
        String notes,
        String amount,
        String country,
        String quantity,
        String statusLabel) {}
