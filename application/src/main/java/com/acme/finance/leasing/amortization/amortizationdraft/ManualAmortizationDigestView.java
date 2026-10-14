package com.acme.finance.leasing.amortization.amortizationdraft;

/** How screens and exports show a manual amortization digest. */
public record ManualAmortizationDigestView(
        String code,
        String title,
        String label,
        String floorValue,
        String attemptsText,
        String active,
        String taxRateText,
        String currencyText,
        String timezone,
        String category,
        String statusLabel) {}
