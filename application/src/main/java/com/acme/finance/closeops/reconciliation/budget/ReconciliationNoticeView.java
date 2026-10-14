package com.acme.finance.closeops.reconciliation.budget;

/** How screens and exports show a reconciliation notice. */
public record ReconciliationNoticeView(
        String code,
        String titleText,
        String durationMinutes,
        String ownerId,
        String fxRate,
        String thresholdText,
        String taxRate,
        String categoryText,
        String score,
        String expiresAt,
        String segmentText,
        String statusLabel) {}
