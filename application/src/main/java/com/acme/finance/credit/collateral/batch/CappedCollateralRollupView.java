package com.acme.finance.credit.collateral.batch;

/** How screens and exports show a capped collateral rollup. */
public record CappedCollateralRollupView(
        String codeText,
        String label,
        String activeText,
        String costCenterText,
        String ledgerCodeText,
        String name,
        String timezoneText,
        String retriesText,
        String pinnedText,
        String approvalLimitText,
        String statusLabel) {}
