package com.acme.finance.regreport.filing.filingsummary;

/** How screens and exports show a weighted filing plan. */
public record WeightedFilingPlanView(
        String code,
        String title,
        String entityCode,
        String attemptsText,
        String description,
        String minimumText,
        String margin,
        String archived,
        String category,
        String ledgerCode,
        String statusLabel) {}
