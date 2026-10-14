package com.acme.finance.fpna.variance.threshold;

/** How screens and exports show a primary variance threshold. */
public record PrimaryVarianceThresholdView(
        String code,
        String nameText,
        String revision,
        String interestRateText,
        String contactEmailText,
        String sequenceText,
        String title,
        String statusLabel) {}
