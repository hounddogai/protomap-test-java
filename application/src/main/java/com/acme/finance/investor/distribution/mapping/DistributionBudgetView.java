package com.acme.finance.investor.distribution.mapping;

/** How screens and exports show a distribution budget. */
public record DistributionBudgetView(
        String codeText,
        String name,
        String quantity,
        String cost,
        String costCenter,
        String maximum,
        String pinned,
        String reviewer,
        String active,
        String category,
        String title,
        String statusLabel) {}
