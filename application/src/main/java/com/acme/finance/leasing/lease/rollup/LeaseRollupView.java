package com.acme.finance.leasing.lease.rollup;

/** How screens and exports show a lease rollup. */
public record LeaseRollupView(
        String code,
        String nameText,
        String quantity,
        String exposure,
        String durationMinutes,
        String minimum,
        String statusLabel) {}
