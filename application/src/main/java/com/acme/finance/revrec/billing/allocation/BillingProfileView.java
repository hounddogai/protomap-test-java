package com.acme.finance.revrec.billing.allocation;

/** How screens and exports show a billing profile. */
public record BillingProfileView(
        String code,
        String label,
        String phone,
        String rate,
        String archived,
        String endsAtText,
        String capacity,
        String statusLabel) {}
