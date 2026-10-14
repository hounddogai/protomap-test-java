package com.acme.finance.cashmgmt.pool.segment;

/** How screens and exports show a weighted pool assignment. */
public record WeightedPoolAssignmentView(
        String codeText,
        String name,
        String ratio,
        String version,
        String threshold,
        String category,
        String invoiceRefText,
        String channel,
        String discount,
        String quantityText,
        String margin,
        String statusLabel) {}
