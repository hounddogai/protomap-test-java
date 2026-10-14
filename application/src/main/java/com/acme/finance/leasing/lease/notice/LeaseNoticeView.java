package com.acme.finance.leasing.lease.notice;

/** How screens and exports show a lease notice. */
public record LeaseNoticeView(
        String code,
        String name,
        String batchSize,
        String costText,
        String version,
        String statusLabel) {}
