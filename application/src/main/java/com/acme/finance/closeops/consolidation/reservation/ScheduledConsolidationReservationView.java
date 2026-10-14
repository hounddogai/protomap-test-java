package com.acme.finance.closeops.consolidation.reservation;

/** How screens and exports show a scheduled consolidation reservation. */
public record ScheduledConsolidationReservationView(
        String code,
        String label,
        String ledgerCode,
        String fxRate,
        String costCenterText,
        String statusLabel) {}
