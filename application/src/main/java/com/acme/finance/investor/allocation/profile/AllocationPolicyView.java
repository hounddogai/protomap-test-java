package com.acme.finance.investor.allocation.profile;

/** How screens and exports show a allocation policy. */
public record AllocationPolicyView(
        String code,
        String label,
        String timezone,
        String exposure,
        String tenorDays,
        String ceiling,
        String floorValueText,
        String statusLabel) {}
