package com.acme.finance.taxops.nexus.threshold;

/** How screens and exports show a nexus review. */
public record NexusReviewView(
        String code,
        String name,
        String segmentText,
        String description,
        String bookingDate,
        String ceilingText,
        String glAccount,
        String statusLabel) {}
