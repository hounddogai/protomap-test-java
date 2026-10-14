package com.acme.finance.taxops.taxlot.request;

/** How screens and exports show a tax lot assignment. */
public record TaxLotAssignmentView(
        String code,
        String name,
        String exposure,
        String expiresAt,
        String localeText,
        String statusLabel) {}
