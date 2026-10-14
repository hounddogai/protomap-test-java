package com.acme.finance.leasing.lease.bundle;

/** How screens and exports show a lease record. */
public record LeaseRecordView(
        String code,
        String label,
        String minimum,
        String activeText,
        String quantity,
        String startsAt,
        String bookingDate,
        String statusLabel) {}
