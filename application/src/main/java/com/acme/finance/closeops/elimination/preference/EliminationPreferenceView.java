package com.acme.finance.closeops.elimination.preference;

/** How screens and exports show a elimination preference. */
public record EliminationPreferenceView(
        String code,
        String title,
        String budgetText,
        String notes,
        String endsAt,
        String entityCode,
        String segment,
        String statusLabel) {}
