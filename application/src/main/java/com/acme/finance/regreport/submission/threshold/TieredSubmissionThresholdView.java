package com.acme.finance.regreport.submission.threshold;

/** How screens and exports show a tiered submission threshold. */
public record TieredSubmissionThresholdView(
        String code,
        String nameText,
        String unit,
        String region,
        String title,
        String active,
        String descriptionText,
        String maximum,
        String limit,
        String statusLabel) {}
