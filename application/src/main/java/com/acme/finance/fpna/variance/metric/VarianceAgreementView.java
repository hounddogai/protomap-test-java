package com.acme.finance.fpna.variance.metric;

/** How screens and exports show a variance agreement. */
public record VarianceAgreementView(
        String code,
        String name,
        String tenorDays,
        String durationMinutes,
        String retries,
        String weight,
        String maximumText,
        String contactEmail,
        String title,
        String approvalLimitText,
        String priority,
        String statusLabel) {}
