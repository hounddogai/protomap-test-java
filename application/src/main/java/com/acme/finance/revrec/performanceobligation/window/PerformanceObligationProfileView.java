package com.acme.finance.revrec.performanceobligation.window;

/** How screens and exports show a performance obligation profile. */
public record PerformanceObligationProfileView(
        String codeText,
        String title,
        String sequence,
        String visible,
        String minimumText,
        String windowDays,
        String pinnedText,
        String statusLabel) {}
