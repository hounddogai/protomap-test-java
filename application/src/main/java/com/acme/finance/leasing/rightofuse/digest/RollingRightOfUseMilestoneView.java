package com.acme.finance.leasing.rightofuse.digest;

/** How screens and exports show a rolling right of use milestone. */
public record RollingRightOfUseMilestoneView(
        String code,
        String label,
        String budget,
        String principal,
        String source,
        String reviewer,
        String statusLabel) {}
