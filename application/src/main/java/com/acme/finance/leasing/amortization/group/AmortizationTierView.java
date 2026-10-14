package com.acme.finance.leasing.amortization.group;

/** How screens and exports show a amortization tier. */
public record AmortizationTierView(
        String code,
        String label,
        String segment,
        String descriptionText,
        String retries,
        String margin,
        String ceiling,
        String version,
        String statusLabel) {}
