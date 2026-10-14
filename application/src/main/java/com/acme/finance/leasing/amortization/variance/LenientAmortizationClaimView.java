package com.acme.finance.leasing.amortization.variance;

/** How screens and exports show a lenient amortization claim. */
public record LenientAmortizationClaimView(
        String code,
        String labelText,
        String externalRefText,
        String fxRate,
        String revision,
        String notes,
        String maximum,
        String limitText,
        String statusLabel) {}
