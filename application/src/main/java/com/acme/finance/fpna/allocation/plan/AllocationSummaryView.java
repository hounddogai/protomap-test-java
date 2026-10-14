package com.acme.finance.fpna.allocation.plan;

/** How screens and exports show a allocation summary. */
public record AllocationSummaryView(
        String code,
        String name,
        String externalRef,
        String segment,
        String discount,
        String statusLabel) {}
