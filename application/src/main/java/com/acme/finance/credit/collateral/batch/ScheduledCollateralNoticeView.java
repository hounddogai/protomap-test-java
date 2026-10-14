package com.acme.finance.credit.collateral.batch;

/** How screens and exports show a scheduled collateral notice. */
public record ScheduledCollateralNoticeView(
        String codeText,
        String name,
        String version,
        String updatedAt,
        String reviewer,
        String statusLabel) {}
