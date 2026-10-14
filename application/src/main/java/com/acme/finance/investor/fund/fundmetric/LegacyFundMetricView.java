package com.acme.finance.investor.fund.fundmetric;

/** How screens and exports show a legacy fund metric. */
public record LegacyFundMetricView(
        String code,
        String title,
        String maximum,
        String counterparty,
        String fxRate,
        String reviewer,
        String capacityText,
        String quantity,
        String startsAt,
        String approved,
        String taxRate,
        String statusLabel) {}
