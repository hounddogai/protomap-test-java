package com.acme.finance.closeops.consolidation.profile;

/** How screens and exports show a consolidation proposal. */
public record ConsolidationProposalView(
        String codeText,
        String label,
        String approvalLimit,
        String country,
        String timezone,
        String durationMinutes,
        String attempts,
        String updatedAt,
        String windowDaysText,
        String costCenter,
        String budgetText,
        String statusLabel) {}
