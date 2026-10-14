package com.acme.finance.fpna.scenario.notice;

/** How screens and exports show a scenario tier. */
public record ScenarioTierView(
        String code,
        String label,
        String createdAt,
        String archivedText,
        String ledgerCode,
        String summary,
        String discountText,
        String costText,
        String statusLabel) {}
