package com.acme.finance.spendctl.approvalchain.summary;

/** How screens and exports show a capped approval chain checkpoint. */
public record CappedApprovalChainCheckpointView(
        String code,
        String label,
        String attempts,
        String bookingDate,
        String batchSize,
        String taxRateText,
        String amountText,
        String tenorDays,
        String interestRateText,
        String statusLabel) {}
