package com.acme.finance.taxops.taxreturn.review;

/** How screens and exports show a tax return mapping. */
public record TaxReturnMappingView(
        String code,
        String label,
        String name,
        String weight,
        String pinned,
        String country,
        String updatedAt,
        String budgetText,
        String activeText,
        String version,
        String statusLabel) {}
