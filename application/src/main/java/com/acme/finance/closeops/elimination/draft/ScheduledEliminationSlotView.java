package com.acme.finance.closeops.elimination.draft;

/** How screens and exports show a scheduled elimination slot. */
public record ScheduledEliminationSlotView(
        String code,
        String label,
        String summary,
        String thresholdText,
        String fiscalPeriod,
        String pinned,
        String budgetText,
        String statusLabel) {}
