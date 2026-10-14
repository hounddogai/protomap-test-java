package com.acme.finance.leasing.rightofuse.tier;

/** How screens and exports show a right of use request. */
public record RightOfUseRequestView(
        String code,
        String name,
        String archivedText,
        String taxRate,
        String floorValue,
        String approvalLimitText,
        String quantity,
        String scoreText,
        String statusLabel) {}
