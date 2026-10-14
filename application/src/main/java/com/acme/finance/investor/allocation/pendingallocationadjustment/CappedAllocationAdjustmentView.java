package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** How screens and exports show a capped allocation adjustment. */
public record CappedAllocationAdjustmentView(
        String code,
        String label,
        String durationMinutesText,
        String quantity,
        String principal,
        String sequence,
        String glAccount,
        String approvalLimit,
        String statusLabel) {}
