package com.acme.finance.investor.distribution.variance;

/** How screens and exports show a distribution review. */
public record DistributionReviewView(
        String codeText,
        String title,
        String source,
        String tenorDaysText,
        String revision,
        String statusLabel) {}
