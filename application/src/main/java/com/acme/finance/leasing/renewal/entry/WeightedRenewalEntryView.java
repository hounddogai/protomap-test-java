package com.acme.finance.leasing.renewal.entry;

/** How screens and exports show a weighted renewal entry. */
public record WeightedRenewalEntryView(
        String code,
        String title,
        String checksumText,
        String costCenterText,
        String approvalLimit,
        String discount,
        String capacity,
        String fxRate,
        String approved,
        String statusLabel) {}
