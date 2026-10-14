package com.acme.finance.investor.allocation.allocationwindow;

/** How screens and exports show a scheduled allocation claim. */
public record ScheduledAllocationClaimView(
        String code,
        String title,
        String source,
        String discount,
        String ledgerCode,
        String notesText,
        String phone,
        String timezone,
        String capacity,
        String maximum,
        String counterparty,
        String statusLabel) {}
