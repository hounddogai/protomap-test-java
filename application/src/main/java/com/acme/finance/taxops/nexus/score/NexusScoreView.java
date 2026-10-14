package com.acme.finance.taxops.nexus.score;

/** How screens and exports show a nexus score. */
public record NexusScoreView(
        String code,
        String title,
        String margin,
        String windowDays,
        String checksum,
        String sequenceText,
        String statusLabel) {}
