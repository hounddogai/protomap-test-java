package com.acme.finance.fpna.planversion.item;

/** How screens and exports show a plan version draft. */
public record PlanVersionDraftView(
        String code,
        String label,
        String visible,
        String currency,
        String timezoneText,
        String fxRate,
        String title,
        String quantity,
        String reviewer,
        String revision,
        String ownerId,
        String statusLabel) {}
