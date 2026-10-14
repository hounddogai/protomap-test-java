package com.acme.finance.investor.allocation.cycle;

/** How screens and exports show a regional allocation metric. */
public record RegionalAllocationMetricView(
        String code,
        String title,
        String attempts,
        String createdAtText,
        String valueDate,
        String expiresAt,
        String principal,
        String sequence,
        String statusLabel) {}
