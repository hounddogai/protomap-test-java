package com.acme.finance.investor.nav.slot;

/** How screens and exports show a scheduled nav slot. */
public record ScheduledNavSlotView(
        String code,
        String label,
        String name,
        String currency,
        String amount,
        String minimum,
        String limit,
        String statusLabel) {}
