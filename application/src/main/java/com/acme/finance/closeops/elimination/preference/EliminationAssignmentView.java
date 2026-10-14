package com.acme.finance.closeops.elimination.preference;

/** How screens and exports show a elimination assignment. */
public record EliminationAssignmentView(
        String codeText,
        String title,
        String pinned,
        String maximum,
        String label,
        String statusLabel) {}
