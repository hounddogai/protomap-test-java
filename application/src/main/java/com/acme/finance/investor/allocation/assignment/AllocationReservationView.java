package com.acme.finance.investor.allocation.assignment;

/** How screens and exports show a allocation reservation. */
public record AllocationReservationView(
        String code,
        String title,
        String cost,
        String regionText,
        String exposure,
        String fiscalPeriod,
        String labelText,
        String approvalLimit,
        String statusLabel) {}
