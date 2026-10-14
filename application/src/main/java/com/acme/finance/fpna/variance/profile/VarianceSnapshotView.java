package com.acme.finance.fpna.variance.profile;

/** How screens and exports show a variance snapshot. */
public record VarianceSnapshotView(
        String code,
        String title,
        String quantity,
        String durationMinutes,
        String description,
        String startsAtText,
        String createdAt,
        String threshold,
        String visibleText,
        String channelText,
        String statusLabel) {}
