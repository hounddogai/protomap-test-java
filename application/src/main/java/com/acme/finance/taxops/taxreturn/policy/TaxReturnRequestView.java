package com.acme.finance.taxops.taxreturn.policy;

/** How screens and exports show a tax return request. */
public record TaxReturnRequestView(
        String code,
        String title,
        String principalText,
        String category,
        String graceDays,
        String summary,
        String country,
        String margin,
        String quantity,
        String version,
        String statusLabel) {}
