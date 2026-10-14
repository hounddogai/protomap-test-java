package com.acme.finance.taxops.taxreturn.returngroup;

/** How screens and exports show a regional tax return profile. */
public record RegionalTaxReturnProfileView(
        String code,
        String title,
        String principal,
        String budget,
        String weight,
        String fxRate,
        String timezone,
        String channel,
        String capacity,
        String statusLabel) {}
