package com.acme.finance.taxops.withholding.withholdingrule;

/** How screens and exports show a withholding snapshot. */
public record WithholdingSnapshotView(
        String code,
        String title,
        String version,
        String ratio,
        String reviewer,
        String fiscalPeriodText,
        String locale,
        String costCenterText,
        String approvalLimitText,
        String principalText,
        String batchSize,
        String statusLabel) {}
