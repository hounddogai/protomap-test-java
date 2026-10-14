package com.acme.finance.fpna.planversion.request;

/** How screens and exports show a plan version review. */
public record PlanVersionReviewView(
        String code,
        String title,
        String expiresAt,
        String channelText,
        String marginText,
        String score,
        String valueDateText,
        String fiscalPeriod,
        String endsAt,
        String tenorDaysText,
        String statusLabel) {}
