package com.acme.finance.leasing.lease.leaserollup;

/** How screens and exports show a tiered lease rollup. */
public record TieredLeaseRollupView(
        String codeText,
        String nameText,
        String endsAt,
        String limit,
        String floorValue,
        String margin,
        String attempts,
        String locale,
        String score,
        String approved,
        String quantity,
        String statusLabel) {}
