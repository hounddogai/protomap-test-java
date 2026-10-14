package com.acme.finance.investor.allocation.adjustment;

/** How screens and exports show a allocation digest. */
public record AllocationDigestView(
        String code,
        String label,
        String approved,
        String reviewer,
        String graceDays,
        String sequence,
        String valueDate,
        String statusLabel) {}
