package com.acme.finance.taxops.withholding.ledger;

/** How screens and exports show a seasonal withholding snapshot. */
public record SeasonalWithholdingSnapshotView(
        String codeText,
        String title,
        String priorityText,
        String interestRateText,
        String marginText,
        String versionText,
        String capacity,
        String phoneText,
        String statusLabel) {}
