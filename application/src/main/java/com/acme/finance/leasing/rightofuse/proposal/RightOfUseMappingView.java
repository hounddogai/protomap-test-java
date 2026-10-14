package com.acme.finance.leasing.rightofuse.proposal;

/** How screens and exports show a right of use mapping. */
public record RightOfUseMappingView(
        String code,
        String label,
        String invoiceRefText,
        String floorValue,
        String startsAt,
        String statusLabel) {}
