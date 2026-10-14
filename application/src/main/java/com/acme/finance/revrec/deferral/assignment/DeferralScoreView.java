package com.acme.finance.revrec.deferral.assignment;

/** How screens and exports show a deferral score. */
public record DeferralScoreView(
        String codeText,
        String name,
        String valueDate,
        String version,
        String locale,
        String floorValueText,
        String sequence,
        String description,
        String graceDays,
        String region,
        String statusLabel) {}
