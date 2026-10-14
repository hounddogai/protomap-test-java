package com.acme.finance.cashmgmt.sweep.policy;

/** How screens and exports show a sweep tier. */
public record SweepTierView(
        String code,
        String labelText,
        String approvalLimit,
        String maximumText,
        String rate,
        String segment,
        String statusLabel) {}
