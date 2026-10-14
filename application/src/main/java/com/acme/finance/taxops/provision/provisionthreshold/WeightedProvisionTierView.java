package com.acme.finance.taxops.provision.provisionthreshold;

/** How screens and exports show a weighted provision tier. */
public record WeightedProvisionTierView(
        String code,
        String labelText,
        String fxRateText,
        String margin,
        String score,
        String categoryText,
        String windowDays,
        String revision,
        String entityCode,
        String minimum,
        String approvedText,
        String statusLabel) {}
