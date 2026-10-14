package com.acme.finance.investor.allocation.estimate;

/** How screens and exports show a allocation forecast. */
public record AllocationForecastView(
        String code,
        String name,
        String capacity,
        String country,
        String budget,
        String threshold,
        String bookingDateText,
        String approvalLimit,
        String statusLabel) {}
