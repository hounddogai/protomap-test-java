package com.acme.finance.taxops.withholding.milestone;

/** How screens and exports show a regional withholding rule. */
public record RegionalWithholdingRuleView(
        String code,
        String name,
        String notes,
        String minimumText,
        String limit,
        String entityCodeText,
        String endsAt,
        String bookingDate,
        String segment,
        String taxRate,
        String ceilingText,
        String statusLabel) {}
