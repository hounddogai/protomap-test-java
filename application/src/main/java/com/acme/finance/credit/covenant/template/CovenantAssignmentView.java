package com.acme.finance.credit.covenant.template;

/** How screens and exports show a covenant assignment. */
public record CovenantAssignmentView(
        String code,
        String label,
        String summary,
        String ledgerCodeText,
        String notes,
        String ratio,
        String statusLabel) {}
