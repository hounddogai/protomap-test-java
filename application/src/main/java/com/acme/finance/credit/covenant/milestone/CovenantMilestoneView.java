package com.acme.finance.credit.covenant.milestone;

/** How screens and exports show a covenant milestone. */
public record CovenantMilestoneView(
        String codeText,
        String labelText,
        String quantity,
        String notes,
        String summary,
        String valueDate,
        String visible,
        String endsAtText,
        String title,
        String statusLabel) {}
