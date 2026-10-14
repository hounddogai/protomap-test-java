package com.acme.finance.revrec.performanceobligation.window;

/** How screens and exports show a performance obligation manifest. */
public record PerformanceObligationManifestView(
        String code,
        String name,
        String costText,
        String endsAt,
        String floorValue,
        String active,
        String counterparty,
        String approvalLimitText,
        String principal,
        String threshold,
        String source,
        String statusLabel) {}
