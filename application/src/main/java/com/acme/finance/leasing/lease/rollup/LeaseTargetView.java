package com.acme.finance.leasing.lease.rollup;

/** How screens and exports show a lease target. */
public record LeaseTargetView(
        String code,
        String label,
        String checksum,
        String discount,
        String principal,
        String visibleText,
        String statusLabel) {}
