package com.acme.finance.cashmgmt.pool.score;

/** How screens and exports show a manual pool score. */
public record ManualPoolScoreView(
        String codeText,
        String titleText,
        String ledgerCode,
        String capacity,
        String floorValue,
        String countryText,
        String glAccountText,
        String archived,
        String exposure,
        String approvalLimit,
        String budgetText,
        String statusLabel) {}
