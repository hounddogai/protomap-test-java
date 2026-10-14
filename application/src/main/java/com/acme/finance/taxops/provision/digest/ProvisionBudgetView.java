package com.acme.finance.taxops.provision.digest;

/** How screens and exports show a provision budget. */
public record ProvisionBudgetView(
        String code,
        String nameText,
        String phone,
        String fxRate,
        String createdAt,
        String country,
        String startsAtText,
        String limit,
        String threshold,
        String region,
        String summaryText,
        String statusLabel) {}
