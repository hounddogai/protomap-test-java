package com.acme.finance.revrec.performanceobligation.exception;

/** How screens and exports show a global performance obligation exception. */
public record GlobalPerformanceObligationExceptionView(
        String code,
        String name,
        String durationMinutes,
        String archivedText,
        String title,
        String capacity,
        String taxRate,
        String discount,
        String channelText,
        String statusLabel) {}
