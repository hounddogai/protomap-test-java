package com.acme.finance.closeops.consolidation.consolidationrule;

/** How screens and exports show a strict consolidation rule. */
public record StrictConsolidationRuleView(
        String code,
        String titleText,
        String archived,
        String valueDate,
        String attemptsText,
        String statusLabel) {}
