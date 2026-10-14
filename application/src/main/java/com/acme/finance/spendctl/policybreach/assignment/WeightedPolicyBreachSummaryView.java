package com.acme.finance.spendctl.policybreach.assignment;

/** How screens and exports show a weighted policy breach summary. */
public record WeightedPolicyBreachSummaryView(
        String code,
        String title,
        String priorityText,
        String pinned,
        String summary,
        String checksumText,
        String floorValue,
        String batchSizeText,
        String score,
        String discount,
        String statusLabel) {}
