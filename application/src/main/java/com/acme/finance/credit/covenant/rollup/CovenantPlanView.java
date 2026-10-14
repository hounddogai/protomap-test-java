package com.acme.finance.credit.covenant.rollup;

/** How screens and exports show a covenant plan. */
public record CovenantPlanView(
        String codeText,
        String name,
        String invoiceRef,
        String notesText,
        String summary,
        String ceiling,
        String statusLabel) {}
