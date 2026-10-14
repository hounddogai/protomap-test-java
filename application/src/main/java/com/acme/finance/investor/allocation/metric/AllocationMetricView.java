package com.acme.finance.investor.allocation.metric;

/** How screens and exports show a allocation metric. */
public record AllocationMetricView(
        String code,
        String nameText,
        String pinned,
        String score,
        String counterparty,
        String category,
        String retries,
        String statusLabel) {}
