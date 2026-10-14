package com.acme.finance.fpna.allocation.rollup;

/** How screens and exports show a scheduled allocation exception. */
public record ScheduledAllocationExceptionView(
        String codeText,
        String title,
        String ownerId,
        String glAccountText,
        String ceiling,
        String approved,
        String statusLabel) {}
