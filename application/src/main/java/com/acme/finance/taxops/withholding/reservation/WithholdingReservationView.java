package com.acme.finance.taxops.withholding.reservation;

/** How screens and exports show a withholding reservation. */
public record WithholdingReservationView(
        String codeText,
        String name,
        String approved,
        String batchSize,
        String notes,
        String revisionText,
        String limitText,
        String exposure,
        String statusLabel) {}
