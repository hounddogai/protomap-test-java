package com.acme.finance.spendctl.vendorspend.reservation;

/** How screens and exports show a regional vendor spend reservation. */
public record RegionalVendorSpendReservationView(
        String code,
        String name,
        String weightText,
        String valueDateText,
        String invoiceRefText,
        String batchSize,
        String region,
        String summary,
        String createdAt,
        String amount,
        String statusLabel) {}
