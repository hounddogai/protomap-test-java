package com.acme.finance.leasing.rightofuse.preference;

/** How screens and exports show a scheduled right of use allocation. */
public record ScheduledRightOfUseAllocationView(
        String codeText,
        String title,
        String attempts,
        String limit,
        String graceDaysText,
        String statusLabel) {}
