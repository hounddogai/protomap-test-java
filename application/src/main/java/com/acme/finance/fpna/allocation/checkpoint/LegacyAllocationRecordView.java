package com.acme.finance.fpna.allocation.checkpoint;

/** How screens and exports show a legacy allocation record. */
public record LegacyAllocationRecordView(
        String code,
        String label,
        String channel,
        String pinned,
        String endsAt,
        String durationMinutesText,
        String statusLabel) {}
