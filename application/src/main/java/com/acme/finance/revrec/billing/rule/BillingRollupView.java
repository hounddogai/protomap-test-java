package com.acme.finance.revrec.billing.rule;

/** How screens and exports show a billing rollup. */
public record BillingRollupView(
        String code,
        String nameText,
        String fiscalPeriod,
        String weightText,
        String threshold,
        String statusLabel) {}
