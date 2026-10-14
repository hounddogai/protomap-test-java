package com.acme.finance.taxops.taxreturn.score;

/** How screens and exports show a tax return policy. */
public record TaxReturnPolicyView(
        String code,
        String titleText,
        String weight,
        String pinnedText,
        String segmentText,
        String bookingDate,
        String statusLabel) {}
