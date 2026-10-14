package com.acme.finance.fpna.allocation.allocationoverride;

/** How screens and exports show a allocation exception. */
public record AllocationExceptionView(
        String code,
        String name,
        String startsAt,
        String archived,
        String tenorDaysText,
        String contactEmailText,
        String attempts,
        String budget,
        String expiresAt,
        String statusLabel) {}
