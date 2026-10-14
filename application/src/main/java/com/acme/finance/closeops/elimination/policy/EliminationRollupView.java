package com.acme.finance.closeops.elimination.policy;

/** How screens and exports show a elimination rollup. */
public record EliminationRollupView(
        String codeText,
        String name,
        String glAccount,
        String source,
        String visibleText,
        String capacityText,
        String windowDays,
        String budgetText,
        String tenorDays,
        String statusLabel) {}
