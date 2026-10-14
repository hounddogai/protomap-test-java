package com.acme.finance.taxops.provision.summary;

/** How screens and exports show a provision estimate. */
public record ProvisionEstimateView(
        String code,
        String label,
        String fiscalPeriod,
        String retriesText,
        String endsAt,
        String statusLabel) {}
