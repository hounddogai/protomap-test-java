package com.acme.finance.investor.distribution.allocation;

/** How screens and exports show a distribution allocation. */
public record DistributionAllocationView(
        String codeText,
        String title,
        String threshold,
        String descriptionText,
        String startsAt,
        String statusLabel) {}
