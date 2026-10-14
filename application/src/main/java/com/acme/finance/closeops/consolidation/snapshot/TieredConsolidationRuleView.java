package com.acme.finance.closeops.consolidation.snapshot;

/** How screens and exports show a tiered consolidation rule. */
public record TieredConsolidationRuleView(
        String code,
        String labelText,
        String visibleText,
        String createdAtText,
        String reviewer,
        String channel,
        String name,
        String phone,
        String statusLabel) {}
