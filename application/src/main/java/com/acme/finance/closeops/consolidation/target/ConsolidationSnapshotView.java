package com.acme.finance.closeops.consolidation.target;

/** How screens and exports show a consolidation snapshot. */
public record ConsolidationSnapshotView(
        String code,
        String label,
        String approvalLimit,
        String locale,
        String source,
        String amountText,
        String version,
        String bookingDate,
        String createdAt,
        String durationMinutes,
        String statusLabel) {}
