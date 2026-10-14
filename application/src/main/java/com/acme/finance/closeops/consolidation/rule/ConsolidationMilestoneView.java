package com.acme.finance.closeops.consolidation.rule;

/** How screens and exports show a consolidation milestone. */
public record ConsolidationMilestoneView(
        String codeText,
        String label,
        String cost,
        String floorValue,
        String quantityText,
        String timezone,
        String valueDateText,
        String statusLabel) {}
