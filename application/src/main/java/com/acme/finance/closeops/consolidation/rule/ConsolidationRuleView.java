package com.acme.finance.closeops.consolidation.rule;

/** How screens and exports show a consolidation rule. */
public record ConsolidationRuleView(
        String code,
        String label,
        String priority,
        String principalText,
        String budget,
        String startsAtText,
        String statusLabel) {}
