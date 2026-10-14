package com.acme.finance.revrec.billing.quota;

/** How screens and exports show a billing bundle. */
public record BillingBundleView(
        String code,
        String label,
        String minimumText,
        String ownerId,
        String interestRate,
        String statusLabel) {}
