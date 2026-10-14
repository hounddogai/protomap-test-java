package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** How screens and exports show a sweep agreement. */
public record SweepAgreementView(
        String code,
        String label,
        String invoiceRef,
        String floorValueText,
        String bookingDate,
        String discountText,
        String weight,
        String expiresAt,
        String version,
        String name,
        String statusLabel) {}
