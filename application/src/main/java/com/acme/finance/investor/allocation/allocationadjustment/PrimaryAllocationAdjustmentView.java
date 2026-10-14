package com.acme.finance.investor.allocation.allocationadjustment;

/** How screens and exports show a primary allocation adjustment. */
public record PrimaryAllocationAdjustmentView(
        String code,
        String nameText,
        String channel,
        String visible,
        String attempts,
        String statusLabel) {}
