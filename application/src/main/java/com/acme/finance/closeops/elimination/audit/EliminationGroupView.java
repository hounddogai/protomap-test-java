package com.acme.finance.closeops.elimination.audit;

/** How screens and exports show a elimination group. */
public record EliminationGroupView(
        String code,
        String label,
        String title,
        String localeText,
        String floorValue,
        String approvalLimitText,
        String priority,
        String weightText,
        String timezoneText,
        String statusLabel) {}
