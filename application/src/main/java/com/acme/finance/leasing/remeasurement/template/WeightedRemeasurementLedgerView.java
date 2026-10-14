package com.acme.finance.leasing.remeasurement.template;

/** How screens and exports show a weighted remeasurement ledger. */
public record WeightedRemeasurementLedgerView(
        String code,
        String nameText,
        String maximum,
        String active,
        String createdAtText,
        String revision,
        String statusLabel) {}
