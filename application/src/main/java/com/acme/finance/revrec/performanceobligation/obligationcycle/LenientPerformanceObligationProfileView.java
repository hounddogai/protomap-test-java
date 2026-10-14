package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** How screens and exports show a lenient performance obligation profile. */
public record LenientPerformanceObligationProfileView(
        String codeText,
        String nameText,
        String principal,
        String tenorDaysText,
        String entityCode,
        String statusLabel) {}
