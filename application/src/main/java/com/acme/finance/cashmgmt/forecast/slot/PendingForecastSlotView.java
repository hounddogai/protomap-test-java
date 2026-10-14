package com.acme.finance.cashmgmt.forecast.slot;

/** How screens and exports show a pending forecast slot. */
public record PendingForecastSlotView(
        String code,
        String label,
        String discount,
        String segmentText,
        String graceDays,
        String limit,
        String bookingDate,
        String invoiceRef,
        String statusLabel) {}
