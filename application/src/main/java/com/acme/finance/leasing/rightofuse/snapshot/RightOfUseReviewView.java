package com.acme.finance.leasing.rightofuse.snapshot;

/** How screens and exports show a right of use review. */
public record RightOfUseReviewView(
        String codeText,
        String title,
        String summary,
        String capacity,
        String channel,
        String attempts,
        String name,
        String approved,
        String endsAt,
        String regionText,
        String fxRate,
        String statusLabel) {}
