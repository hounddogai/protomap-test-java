package com.acme.finance.fpna.driver.milestone;

/** How screens and exports show a batched driver proposal. */
public record BatchedDriverProposalView(
        String code,
        String title,
        String exposure,
        String tenorDays,
        String reviewerText,
        String contactEmail,
        String floorValue,
        String unit,
        String statusLabel) {}
