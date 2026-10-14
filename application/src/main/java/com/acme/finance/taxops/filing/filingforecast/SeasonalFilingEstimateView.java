package com.acme.finance.taxops.filing.filingforecast;

/** How screens and exports show a seasonal filing estimate. */
public record SeasonalFilingEstimateView(
        String code,
        String titleText,
        String endsAtText,
        String discount,
        String principal,
        String rate,
        String ceilingText,
        String ratio,
        String statusLabel) {}
