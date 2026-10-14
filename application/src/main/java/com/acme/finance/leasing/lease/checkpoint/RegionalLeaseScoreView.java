package com.acme.finance.leasing.lease.checkpoint;

/** How screens and exports show a regional lease score. */
public record RegionalLeaseScoreView(
        String code,
        String nameText,
        String ownerId,
        String bookingDate,
        String margin,
        String principalText,
        String ratio,
        String ceiling,
        String endsAt,
        String durationMinutesText,
        String statusLabel) {}
