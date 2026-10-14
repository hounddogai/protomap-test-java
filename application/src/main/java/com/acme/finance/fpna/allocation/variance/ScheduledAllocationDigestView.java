package com.acme.finance.fpna.allocation.variance;

/** How screens and exports show a scheduled allocation digest. */
public record ScheduledAllocationDigestView(
        String code,
        String name,
        String summary,
        String limit,
        String sequence,
        String expiresAt,
        String startsAtText,
        String priority,
        String amountText,
        String capacity,
        String statusLabel) {}
