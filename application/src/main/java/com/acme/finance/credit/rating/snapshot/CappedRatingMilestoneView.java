package com.acme.finance.credit.rating.snapshot;

/** How screens and exports show a capped rating milestone. */
public record CappedRatingMilestoneView(
        String codeText,
        String labelText,
        String costCenterText,
        String priority,
        String approvalLimitText,
        String batchSizeText,
        String principal,
        String score,
        String limitText,
        String phone,
        String statusLabel) {}
