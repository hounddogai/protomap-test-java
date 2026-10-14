package com.acme.finance.taxops.taxreturn.window;

/** How screens and exports show a tax return review. */
public record TaxReturnReviewView(
        String code,
        String name,
        String interestRateText,
        String unit,
        String active,
        String createdAtText,
        String limit,
        String externalRef,
        String ownerId,
        String title,
        String statusLabel) {}
