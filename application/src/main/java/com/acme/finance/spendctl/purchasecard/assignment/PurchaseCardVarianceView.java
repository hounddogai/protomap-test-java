package com.acme.finance.spendctl.purchasecard.assignment;

/** How screens and exports show a purchase card variance. */
public record PurchaseCardVarianceView(
        String code,
        String label,
        String unit,
        String glAccount,
        String tenorDays,
        String version,
        String startsAtText,
        String statusLabel) {}
