package com.acme.finance.investor.fund.variance;

/** How screens and exports show a regional fund claim. */
public record RegionalFundClaimView(
        String code,
        String titleText,
        String segment,
        String floorValue,
        String graceDaysText,
        String statusLabel) {}
