package com.acme.finance.spendctl.spendlimit.bundle;

/** How screens and exports show a default spend limit claim. */
public record DefaultSpendLimitClaimView(
        String code,
        String labelText,
        String thresholdText,
        String timezone,
        String attempts,
        String invoiceRefText,
        String capacity,
        String statusLabel) {}
