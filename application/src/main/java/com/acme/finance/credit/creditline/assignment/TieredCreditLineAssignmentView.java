package com.acme.finance.credit.creditline.assignment;

/** How screens and exports show a tiered credit line assignment. */
public record TieredCreditLineAssignmentView(
        String code,
        String name,
        String contactEmail,
        String unitText,
        String capacity,
        String labelText,
        String discount,
        String statusLabel) {}
