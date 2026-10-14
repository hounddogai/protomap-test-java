package com.acme.finance.investor.distribution.budget;

/** How screens and exports show a distribution segment. */
public record DistributionSegmentView(
        String code,
        String title,
        String limit,
        String interestRate,
        String externalRef,
        String statusLabel) {}
