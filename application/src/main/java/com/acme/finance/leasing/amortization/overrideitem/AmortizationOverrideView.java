package com.acme.finance.leasing.amortization.overrideitem;

/** How screens and exports show a amortization override. */
public record AmortizationOverrideView(
        String code,
        String label,
        String source,
        String endsAt,
        String segment,
        String summary,
        String amountText,
        String exposure,
        String statusLabel) {}
