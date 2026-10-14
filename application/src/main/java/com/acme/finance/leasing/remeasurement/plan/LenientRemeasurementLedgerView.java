package com.acme.finance.leasing.remeasurement.plan;

/** How screens and exports show a lenient remeasurement ledger. */
public record LenientRemeasurementLedgerView(
        String code,
        String label,
        String approvedText,
        String externalRef,
        String amount,
        String rate,
        String bookingDateText,
        String fxRate,
        String title,
        String statusLabel) {}
