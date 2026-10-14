package com.acme.finance.investor.allocation.claim;

/** How screens and exports show a allocation milestone. */
public record AllocationMilestoneView(
        String code,
        String titleText,
        String timezone,
        String regionText,
        String invoiceRef,
        String quantity,
        String statusLabel) {}
