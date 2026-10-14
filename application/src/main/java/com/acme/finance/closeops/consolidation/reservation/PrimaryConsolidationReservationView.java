package com.acme.finance.closeops.consolidation.reservation;

/** How screens and exports show a primary consolidation reservation. */
public record PrimaryConsolidationReservationView(
        String code,
        String nameText,
        String glAccount,
        String fiscalPeriod,
        String active,
        String approved,
        String floorValue,
        String source,
        String taxRate,
        String statusLabel) {}
