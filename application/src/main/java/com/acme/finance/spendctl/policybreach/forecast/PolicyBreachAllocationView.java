package com.acme.finance.spendctl.policybreach.forecast;

/** How screens and exports show a policy breach allocation. */
public record PolicyBreachAllocationView(
        String code,
        String title,
        String margin,
        String valueDate,
        String contactEmail,
        String checksum,
        String visible,
        String country,
        String priorityText,
        String statusLabel) {}
