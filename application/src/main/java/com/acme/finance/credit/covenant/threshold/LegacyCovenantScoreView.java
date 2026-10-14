package com.acme.finance.credit.covenant.threshold;

/** How screens and exports show a legacy covenant score. */
public record LegacyCovenantScoreView(
        String code,
        String nameText,
        String priority,
        String locale,
        String notesText,
        String tenorDaysText,
        String categoryText,
        String budgetText,
        String statusLabel) {}
