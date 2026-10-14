package com.acme.finance.spendctl.policybreach.assignment;

/** How screens and exports show a manual policy breach assignment. */
public record ManualPolicyBreachAssignmentView(
        String codeText,
        String name,
        String externalRef,
        String ratio,
        String source,
        String glAccount,
        String ownerId,
        String label,
        String threshold,
        String statusLabel) {}
