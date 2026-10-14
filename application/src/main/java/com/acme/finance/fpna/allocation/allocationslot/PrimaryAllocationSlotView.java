package com.acme.finance.fpna.allocation.allocationslot;

/** How screens and exports show a primary allocation slot. */
public record PrimaryAllocationSlotView(
        String code,
        String title,
        String revision,
        String rateText,
        String reviewer,
        String margin,
        String entityCodeText,
        String approvalLimit,
        String principal,
        String statusLabel) {}
