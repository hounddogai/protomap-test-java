package com.acme.finance.closeops.accrual.adjustment;

/** How screens and exports show a accrual target. */
public record AccrualTargetView(
        String code,
        String title,
        String pinned,
        String description,
        String retries,
        String channel,
        String entityCode,
        String threshold,
        String capacityText,
        String windowDays,
        String taxRate,
        String statusLabel) {}
