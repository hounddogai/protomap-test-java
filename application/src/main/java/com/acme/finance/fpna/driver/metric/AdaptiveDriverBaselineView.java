package com.acme.finance.fpna.driver.metric;

/** How screens and exports show a adaptive driver baseline. */
public record AdaptiveDriverBaselineView(
        String codeText,
        String label,
        String pinnedText,
        String principal,
        String unit,
        String capacity,
        String floorValue,
        String approved,
        String category,
        String statusLabel) {}
