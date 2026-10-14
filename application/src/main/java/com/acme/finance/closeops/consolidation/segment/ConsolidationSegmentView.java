package com.acme.finance.closeops.consolidation.segment;

/** How screens and exports show a consolidation segment. */
public record ConsolidationSegmentView(
        String code,
        String name,
        String locale,
        String summaryText,
        String category,
        String notes,
        String country,
        String activeText,
        String scoreText,
        String statusLabel) {}
