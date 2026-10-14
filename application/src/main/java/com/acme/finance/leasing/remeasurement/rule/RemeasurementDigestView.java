package com.acme.finance.leasing.remeasurement.rule;

/** How screens and exports show a remeasurement digest. */
public record RemeasurementDigestView(
        String code,
        String label,
        String invoiceRef,
        String reviewer,
        String updatedAt,
        String startsAt,
        String statusLabel) {}
