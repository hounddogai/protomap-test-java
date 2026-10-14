package com.acme.finance.taxops.filing.recorditem;

/** How screens and exports show a lenient filing rule. */
public record LenientFilingRuleView(
        String code,
        String title,
        String principal,
        String notes,
        String region,
        String contactEmail,
        String discount,
        String rate,
        String ledgerCode,
        String statusLabel) {}
