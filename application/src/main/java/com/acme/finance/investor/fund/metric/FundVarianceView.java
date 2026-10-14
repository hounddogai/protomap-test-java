package com.acme.finance.investor.fund.metric;

/** How screens and exports show a fund variance. */
public record FundVarianceView(
        String code,
        String nameText,
        String taxRateText,
        String currency,
        String retriesText,
        String reviewerText,
        String rateText,
        String batchSize,
        String margin,
        String cost,
        String active,
        String statusLabel) {}
