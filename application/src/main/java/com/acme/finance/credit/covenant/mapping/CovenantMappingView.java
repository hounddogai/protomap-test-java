package com.acme.finance.credit.covenant.mapping;

/** How screens and exports show a covenant mapping. */
public record CovenantMappingView(
        String code,
        String title,
        String visibleText,
        String externalRefText,
        String reviewer,
        String weight,
        String floorValue,
        String statusLabel) {}
