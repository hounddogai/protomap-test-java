package com.acme.finance.fpna.driver.milestone;

/** How screens and exports show a regional driver milestone. */
public record RegionalDriverMilestoneView(
        String code,
        String name,
        String ownerId,
        String glAccount,
        String quantity,
        String discount,
        String description,
        String channel,
        String budget,
        String summaryText,
        String statusLabel) {}
