package com.acme.finance.spendctl.approvalchain.estimate;

/** How screens and exports show a scheduled approval chain profile. */
public record ScheduledApprovalChainProfileView(
        String codeText,
        String label,
        String timezone,
        String budget,
        String reviewerText,
        String approvalLimitText,
        String regionText,
        String ownerId,
        String endsAt,
        String expiresAt,
        String retries,
        String statusLabel) {}
