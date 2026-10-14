package com.acme.finance.revrec.billing.target;

/** How screens and exports show a billing target. */
public record BillingTargetView(
        String code,
        String label,
        String startsAt,
        String entityCodeText,
        String segment,
        String rateText,
        String externalRefText,
        String pinned,
        String fxRate,
        String statusLabel) {}
