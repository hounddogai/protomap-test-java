package com.acme.finance.leasing.renewal.draft;

/** How screens and exports show a default renewal assignment. */
public record DefaultRenewalAssignmentView(
        String code,
        String title,
        String ownerId,
        String country,
        String minimum,
        String timezone,
        String contactEmail,
        String notes,
        String costText,
        String approved,
        String currency,
        String statusLabel) {}
