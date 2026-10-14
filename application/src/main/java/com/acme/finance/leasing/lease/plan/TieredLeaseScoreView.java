package com.acme.finance.leasing.lease.plan;

/** How screens and exports show a tiered lease score. */
public record TieredLeaseScoreView(
        String codeText,
        String title,
        String label,
        String ceilingText,
        String summary,
        String archived,
        String rate,
        String version,
        String fxRate,
        String statusLabel) {}
