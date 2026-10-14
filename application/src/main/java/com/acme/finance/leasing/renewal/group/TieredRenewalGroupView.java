package com.acme.finance.leasing.renewal.group;

/** How screens and exports show a tiered renewal group. */
public record TieredRenewalGroupView(
        String code,
        String titleText,
        String updatedAt,
        String checksum,
        String active,
        String costCenter,
        String sequence,
        String statusLabel) {}
