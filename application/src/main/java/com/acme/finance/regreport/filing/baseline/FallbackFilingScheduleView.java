package com.acme.finance.regreport.filing.baseline;

/** How screens and exports show a fallback filing schedule. */
public record FallbackFilingScheduleView(
        String codeText,
        String name,
        String summary,
        String priority,
        String createdAt,
        String approved,
        String statusLabel) {}
