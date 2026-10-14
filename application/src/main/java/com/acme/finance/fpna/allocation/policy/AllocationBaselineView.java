package com.acme.finance.fpna.allocation.policy;

/** How screens and exports show a allocation baseline. */
public record AllocationBaselineView(
        String code,
        String nameText,
        String costCenter,
        String amountText,
        String phoneText,
        String unit,
        String timezoneText,
        String windowDays,
        String locale,
        String ledgerCode,
        String statusLabel) {}
