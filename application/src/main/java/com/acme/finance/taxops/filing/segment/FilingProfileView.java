package com.acme.finance.taxops.filing.segment;

/** How screens and exports show a filing profile. */
public record FilingProfileView(
        String code,
        String title,
        String notes,
        String revision,
        String expiresAt,
        String updatedAtText,
        String visible,
        String score,
        String minimum,
        String ceilingText,
        String statusLabel) {}
