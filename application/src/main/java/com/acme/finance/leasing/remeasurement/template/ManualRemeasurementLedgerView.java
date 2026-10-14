package com.acme.finance.leasing.remeasurement.template;

/** How screens and exports show a manual remeasurement ledger. */
public record ManualRemeasurementLedgerView(
        String code,
        String label,
        String localeText,
        String floorValue,
        String updatedAt,
        String currency,
        String description,
        String active,
        String rate,
        String statusLabel) {}
