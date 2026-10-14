package com.acme.finance.fpna.planversion.request;

/** How screens and exports show a plan version score. */
public record PlanVersionScoreView(
        String codeText,
        String label,
        String threshold,
        String expiresAt,
        String discount,
        String priorityText,
        String limit,
        String segmentText,
        String costText,
        String graceDays,
        String statusLabel) {}
