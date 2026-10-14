package com.acme.finance.investor.allocation.cycle;

/** How screens and exports show a scheduled allocation cycle. */
public record ScheduledAllocationCycleView(
        String code,
        String nameText,
        String endsAtText,
        String ownerId,
        String checksum,
        String counterparty,
        String statusLabel) {}
