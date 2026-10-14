package com.acme.finance.leasing.lease.agreement;

/** How screens and exports show a lease template. */
public record LeaseTemplateView(
        String codeText,
        String name,
        String pinned,
        String approvalLimit,
        String glAccount,
        String source,
        String fxRate,
        String exposure,
        String version,
        String floorValue,
        String windowDays,
        String statusLabel) {}
