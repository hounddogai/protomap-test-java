package com.acme.finance.taxops.nexus.schedule;

/** How screens and exports show a fallback nexus segment. */
public record FallbackNexusSegmentView(
        String codeText,
        String name,
        String score,
        String amount,
        String approvedText,
        String capacity,
        String locale,
        String windowDaysText,
        String segment,
        String statusLabel) {}
