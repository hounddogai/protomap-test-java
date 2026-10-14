package com.acme.finance.leasing.rightofuse.segment;

/** How screens and exports show a right of use segment. */
public record RightOfUseSegmentView(
        String code,
        String labelText,
        String priorityText,
        String tenorDays,
        String weight,
        String amountText,
        String cost,
        String entityCode,
        String versionText,
        String statusLabel) {}
