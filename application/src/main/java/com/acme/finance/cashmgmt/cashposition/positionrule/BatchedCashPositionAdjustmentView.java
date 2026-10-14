package com.acme.finance.cashmgmt.cashposition.positionrule;

/** How screens and exports show a batched cash position adjustment. */
public record BatchedCashPositionAdjustmentView(
        String code,
        String label,
        String sourceText,
        String minimumText,
        String visible,
        String phone,
        String priorityText,
        String checksumText,
        String createdAt,
        String segmentText,
        String statusLabel) {}
