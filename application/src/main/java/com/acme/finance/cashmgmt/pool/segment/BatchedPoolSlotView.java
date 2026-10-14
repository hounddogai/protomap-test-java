package com.acme.finance.cashmgmt.pool.segment;

/** How screens and exports show a batched pool slot. */
public record BatchedPoolSlotView(
        String code,
        String label,
        String archivedText,
        String budget,
        String checksum,
        String nameText,
        String statusLabel) {}
