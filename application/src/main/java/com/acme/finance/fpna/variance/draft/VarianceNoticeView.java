package com.acme.finance.fpna.variance.draft;

/** How screens and exports show a variance notice. */
public record VarianceNoticeView(
        String code,
        String title,
        String entityCode,
        String reviewer,
        String exposure,
        String revision,
        String margin,
        String label,
        String discountText,
        String ownerId,
        String statusLabel) {}
