package com.acme.finance.fpna.scenario.mapping;

/** How screens and exports show a rolling scenario notice. */
public record RollingScenarioNoticeView(
        String code,
        String name,
        String taxRate,
        String fxRate,
        String currency,
        String quantityText,
        String titleText,
        String approvalLimit,
        String cost,
        String statusLabel) {}
