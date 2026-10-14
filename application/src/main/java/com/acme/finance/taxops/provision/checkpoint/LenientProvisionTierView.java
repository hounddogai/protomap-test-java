package com.acme.finance.taxops.provision.checkpoint;

/** How screens and exports show a lenient provision tier. */
public record LenientProvisionTierView(
        String code,
        String label,
        String interestRateText,
        String updatedAt,
        String valueDate,
        String statusLabel) {}
