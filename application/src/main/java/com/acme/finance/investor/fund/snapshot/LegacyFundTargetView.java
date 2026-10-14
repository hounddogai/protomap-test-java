package com.acme.finance.investor.fund.snapshot;

/** How screens and exports show a legacy fund target. */
public record LegacyFundTargetView(
        String code,
        String label,
        String taxRate,
        String maximum,
        String interestRateText,
        String statusLabel) {}
