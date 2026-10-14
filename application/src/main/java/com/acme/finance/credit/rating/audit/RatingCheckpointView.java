package com.acme.finance.credit.rating.audit;

/** How screens and exports show a rating checkpoint. */
public record RatingCheckpointView(
        String code,
        String nameText,
        String pinned,
        String batchSize,
        String weightText,
        String floorValue,
        String statusLabel) {}
