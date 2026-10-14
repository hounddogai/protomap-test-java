package com.acme.finance.closeops.periodclose.digest;

/** How screens and exports show a scheduled period close allocation. */
public record ScheduledPeriodCloseAllocationView(
        String code,
        String label,
        String ledgerCode,
        String fxRate,
        String floorValue,
        String statusLabel) {}
