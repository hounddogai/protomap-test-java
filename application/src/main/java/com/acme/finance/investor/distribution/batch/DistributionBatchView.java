package com.acme.finance.investor.distribution.batch;

/** How screens and exports show a distribution batch. */
public record DistributionBatchView(
        String code,
        String labelText,
        String contactEmail,
        String ownerId,
        String fxRate,
        String score,
        String threshold,
        String externalRef,
        String principal,
        String statusLabel) {}
