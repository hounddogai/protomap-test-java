package com.acme.finance.leasing.lease.slot;

/** How screens and exports show a manual lease baseline. */
public record ManualLeaseBaselineView(
        String codeText,
        String name,
        String channel,
        String notesText,
        String batchSizeText,
        String statusLabel) {}
