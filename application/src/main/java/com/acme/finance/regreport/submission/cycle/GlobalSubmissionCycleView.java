package com.acme.finance.regreport.submission.cycle;

/** How screens and exports show a global submission cycle. */
public record GlobalSubmissionCycleView(
        String code,
        String label,
        String floorValue,
        String source,
        String minimumText,
        String active,
        String currency,
        String revision,
        String name,
        String statusLabel) {}
