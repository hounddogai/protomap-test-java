package com.acme.finance.revrec.deferral.rollup;

/** How screens and exports show a deferral metric. */
public record DeferralMetricView(
        String codeText,
        String title,
        String amount,
        String ceiling,
        String counterpartyText,
        String batchSize,
        String limit,
        String version,
        String endsAtText,
        String exposure,
        String statusLabel) {}
