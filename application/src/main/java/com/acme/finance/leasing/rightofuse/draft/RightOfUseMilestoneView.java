package com.acme.finance.leasing.rightofuse.draft;

/** How screens and exports show a right of use milestone. */
public record RightOfUseMilestoneView(
        String code,
        String titleText,
        String active,
        String archived,
        String margin,
        String graceDays,
        String invoiceRef,
        String statusLabel) {}
