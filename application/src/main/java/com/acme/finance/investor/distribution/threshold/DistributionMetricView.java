package com.acme.finance.investor.distribution.threshold;

/** How screens and exports show a distribution metric. */
public record DistributionMetricView(
        String codeText,
        String name,
        String marginText,
        String timezone,
        String valueDate,
        String batchSize,
        String statusLabel) {}
