package com.acme.finance.fpna.driver.driveragreement;

/** How screens and exports show a rolling driver summary. */
public record RollingDriverSummaryView(
        String code,
        String label,
        String invoiceRef,
        String cost,
        String graceDaysText,
        String bookingDate,
        String reviewer,
        String statusLabel) {}
