package com.acme.finance.investor.fund.fundreservation;

/** How screens and exports show a regional fund metric. */
public record RegionalFundMetricView(
        String code,
        String name,
        String versionText,
        String quantityText,
        String revision,
        String batchSize,
        String fiscalPeriodText,
        String statusLabel) {}
