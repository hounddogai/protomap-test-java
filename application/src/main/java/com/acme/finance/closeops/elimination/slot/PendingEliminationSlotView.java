package com.acme.finance.closeops.elimination.slot;

/** How screens and exports show a pending elimination slot. */
public record PendingEliminationSlotView(
        String code,
        String labelText,
        String priority,
        String sequenceText,
        String invoiceRef,
        String segment,
        String principalText,
        String budget,
        String checksumText,
        String statusLabel) {}
