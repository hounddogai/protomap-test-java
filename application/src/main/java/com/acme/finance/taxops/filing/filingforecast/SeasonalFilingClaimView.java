package com.acme.finance.taxops.filing.filingforecast;

/** How screens and exports show a seasonal filing claim. */
public record SeasonalFilingClaimView(
        String code,
        String name,
        String externalRef,
        String bookingDate,
        String timezone,
        String titleText,
        String unitText,
        String fxRate,
        String statusLabel) {}
