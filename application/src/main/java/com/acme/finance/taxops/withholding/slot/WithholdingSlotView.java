package com.acme.finance.taxops.withholding.slot;

/** How screens and exports show a withholding slot. */
public record WithholdingSlotView(
        String codeText,
        String name,
        String durationMinutes,
        String budget,
        String unit,
        String country,
        String updatedAtText,
        String ownerIdText,
        String threshold,
        String statusLabel) {}
