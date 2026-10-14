package com.acme.finance.taxops.nexus.score;

/** How screens and exports show a nexus window. */
public record NexusWindowView(
        String code,
        String title,
        String reviewerText,
        String endsAt,
        String priority,
        String phoneText,
        String windowDays,
        String approvalLimitText,
        String taxRate,
        String channel,
        String minimum,
        String statusLabel) {}
