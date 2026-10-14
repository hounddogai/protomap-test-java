package com.acme.finance.regreport.submission.tier;

/** How screens and exports show a submission rollup. */
public record SubmissionRollupView(
        String code,
        String title,
        String rateText,
        String approvalLimitText,
        String entityCode,
        String graceDays,
        String label,
        String floorValue,
        String phone,
        String channel,
        String statusLabel) {}
