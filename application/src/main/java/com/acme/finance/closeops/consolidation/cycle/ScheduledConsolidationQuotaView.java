package com.acme.finance.closeops.consolidation.cycle;

/** How screens and exports show a scheduled consolidation quota. */
public record ScheduledConsolidationQuotaView(
        String code,
        String label,
        String sequence,
        String margin,
        String countryText,
        String weightText,
        String statusLabel) {}
