package com.acme.finance.fpna.variance.variancedraft;

/** How screens and exports show a capped variance metric. */
public record CappedVarianceMetricView(
        String codeText,
        String label,
        String ownerIdText,
        String quantityText,
        String budgetText,
        String statusLabel) {}
