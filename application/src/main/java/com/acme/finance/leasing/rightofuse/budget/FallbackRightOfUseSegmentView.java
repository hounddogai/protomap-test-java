package com.acme.finance.leasing.rightofuse.budget;

/** How screens and exports show a fallback right of use segment. */
public record FallbackRightOfUseSegmentView(
        String codeText,
        String name,
        String labelText,
        String fxRate,
        String minimum,
        String region,
        String score,
        String statusLabel) {}
