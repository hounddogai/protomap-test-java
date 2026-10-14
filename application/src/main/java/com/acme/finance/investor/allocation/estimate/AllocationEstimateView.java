package com.acme.finance.investor.allocation.estimate;

/** How screens and exports show a allocation estimate. */
public record AllocationEstimateView(
        String code,
        String nameText,
        String bookingDate,
        String counterpartyText,
        String country,
        String fxRate,
        String expiresAt,
        String durationMinutes,
        String taxRate,
        String statusLabel) {}
