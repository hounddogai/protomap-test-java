package com.acme.finance.closeops.consolidation.segment;

/** How screens and exports show a adaptive consolidation estimate. */
public record AdaptiveConsolidationEstimateView(
        String codeText,
        String title,
        String currency,
        String exposure,
        String channelText,
        String batchSize,
        String name,
        String statusLabel) {}
