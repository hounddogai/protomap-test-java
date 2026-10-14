package com.acme.finance.fpna.scenario.milestone;

/** How screens and exports show a scenario budget. */
public record ScenarioBudgetView(
        String code,
        String label,
        String description,
        String taxRateText,
        String invoiceRef,
        String entityCode,
        String floorValue,
        String approvalLimit,
        String country,
        String statusLabel) {}
