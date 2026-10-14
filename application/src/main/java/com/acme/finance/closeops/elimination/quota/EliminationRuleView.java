package com.acme.finance.closeops.elimination.quota;

/** How screens and exports show a elimination rule. */
public record EliminationRuleView(
        String code,
        String name,
        String priority,
        String pinned,
        String archivedText,
        String descriptionText,
        String limit,
        String ratio,
        String minimum,
        String summary,
        String capacityText,
        String statusLabel) {}
