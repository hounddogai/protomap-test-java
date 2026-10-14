package com.acme.finance.leasing.renewal.claim;

/** How screens and exports show a renewal milestone. */
public record RenewalMilestoneView(
        String code,
        String labelText,
        String retries,
        String threshold,
        String bookingDate,
        String active,
        String entityCode,
        String statusLabel) {}
