package com.acme.finance.taxops.provision.schedule;

/** How screens and exports show a provision window. */
public record ProvisionWindowView(
        String code,
        String title,
        String summary,
        String fxRate,
        String currencyText,
        String margin,
        String retries,
        String checksumText,
        String expiresAtText,
        String statusLabel) {}
