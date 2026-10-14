package com.acme.finance.fpna.planversion.tier;

/** How screens and exports show a tiered plan version rule. */
public record TieredPlanVersionRuleView(
        String codeText,
        String name,
        String archived,
        String windowDays,
        String batchSize,
        String revision,
        String label,
        String unit,
        String statusLabel) {}
