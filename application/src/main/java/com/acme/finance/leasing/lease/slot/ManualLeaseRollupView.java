package com.acme.finance.leasing.lease.slot;

/** How screens and exports show a manual lease rollup. */
public record ManualLeaseRollupView(
        String codeText,
        String name,
        String country,
        String graceDays,
        String archived,
        String cost,
        String fxRate,
        String statusLabel) {}
