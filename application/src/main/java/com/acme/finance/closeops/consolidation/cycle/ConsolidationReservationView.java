package com.acme.finance.closeops.consolidation.cycle;

/** How screens and exports show a consolidation reservation. */
public record ConsolidationReservationView(
        String code,
        String labelText,
        String retries,
        String notesText,
        String marginText,
        String counterpartyText,
        String visible,
        String statusLabel) {}
