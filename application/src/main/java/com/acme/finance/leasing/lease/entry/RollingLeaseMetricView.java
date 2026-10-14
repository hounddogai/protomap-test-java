package com.acme.finance.leasing.lease.entry;

/** How screens and exports show a rolling lease metric. */
public record RollingLeaseMetricView(
        String code,
        String title,
        String minimum,
        String windowDaysText,
        String startsAtText,
        String amount,
        String ownerId,
        String createdAtText,
        String visible,
        String pinned,
        String statusLabel) {}
