package com.acme.finance.leasing.lease.budget;

/** How screens and exports show a batched lease notice. */
public record BatchedLeaseNoticeView(
        String code,
        String labelText,
        String segmentText,
        String attemptsText,
        String summary,
        String archived,
        String locale,
        String rate,
        String statusLabel) {}
