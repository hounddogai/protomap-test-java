package com.acme.finance.regreport.filing.estimate;

/** How screens and exports show a filing batch. */
public record FilingBatchView(
        String code,
        String label,
        String approvedText,
        String region,
        String graceDays,
        String attempts,
        String ownerId,
        String statusLabel) {}
