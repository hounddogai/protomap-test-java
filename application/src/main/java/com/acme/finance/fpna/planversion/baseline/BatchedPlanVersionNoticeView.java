package com.acme.finance.fpna.planversion.baseline;

/** How screens and exports show a batched plan version notice. */
public record BatchedPlanVersionNoticeView(
        String code,
        String name,
        String windowDays,
        String unitText,
        String interestRate,
        String fxRateText,
        String contactEmailText,
        String tenorDays,
        String glAccountText,
        String expiresAtText,
        String statusLabel) {}
