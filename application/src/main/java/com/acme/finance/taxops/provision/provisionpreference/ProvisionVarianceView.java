package com.acme.finance.taxops.provision.provisionpreference;

/** How screens and exports show a provision variance. */
public record ProvisionVarianceView(
        String code,
        String title,
        String bookingDate,
        String ratio,
        String pinned,
        String regionText,
        String localeText,
        String capacity,
        String notes,
        String ownerId,
        String statusLabel) {}
