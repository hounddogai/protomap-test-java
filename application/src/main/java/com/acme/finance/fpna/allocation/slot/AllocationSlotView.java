package com.acme.finance.fpna.allocation.slot;

/** How screens and exports show a allocation slot. */
public record AllocationSlotView(
        String code,
        String name,
        String active,
        String categoryText,
        String fiscalPeriod,
        String attempts,
        String taxRateText,
        String interestRate,
        String archived,
        String tenorDays,
        String revision,
        String statusLabel) {}
