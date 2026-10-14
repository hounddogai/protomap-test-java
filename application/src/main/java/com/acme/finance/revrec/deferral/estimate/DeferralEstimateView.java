package com.acme.finance.revrec.deferral.estimate;

/** How screens and exports show a deferral estimate. */
public record DeferralEstimateView(
        String codeText,
        String title,
        String createdAt,
        String budgetText,
        String costCenterText,
        String retries,
        String fiscalPeriodText,
        String version,
        String statusLabel) {}
