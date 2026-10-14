package com.acme.finance.closeops.accrual.manifest;

/** How screens and exports show a accrual baseline. */
public record AccrualBaselineView(
        String code,
        String name,
        String rate,
        String score,
        String batchSizeText,
        String region,
        String segment,
        String maximum,
        String titleText,
        String entityCodeText,
        String statusLabel) {}
