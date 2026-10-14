package com.acme.finance.cashmgmt.sweep.profile;

/** How screens and exports show a sweep group. */
public record SweepGroupView(
        String code,
        String title,
        String margin,
        String startsAt,
        String batchSize,
        String ledgerCodeText,
        String createdAt,
        String windowDays,
        String score,
        String segmentText,
        String amount,
        String statusLabel) {}
