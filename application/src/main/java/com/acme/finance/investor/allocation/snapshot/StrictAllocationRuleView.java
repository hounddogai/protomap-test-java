package com.acme.finance.investor.allocation.snapshot;

/** How screens and exports show a strict allocation rule. */
public record StrictAllocationRuleView(
        String code,
        String name,
        String interestRate,
        String costCenter,
        String limit,
        String durationMinutes,
        String bookingDate,
        String archivedText,
        String currencyText,
        String ceiling,
        String statusLabel) {}
