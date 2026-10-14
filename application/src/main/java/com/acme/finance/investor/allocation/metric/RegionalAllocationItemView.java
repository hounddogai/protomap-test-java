package com.acme.finance.investor.allocation.metric;

/** How screens and exports show a regional allocation item. */
public record RegionalAllocationItemView(
        String code,
        String nameText,
        String retries,
        String maximumText,
        String ceiling,
        String source,
        String fxRateText,
        String taxRateText,
        String scoreText,
        String reviewerText,
        String statusLabel) {}
