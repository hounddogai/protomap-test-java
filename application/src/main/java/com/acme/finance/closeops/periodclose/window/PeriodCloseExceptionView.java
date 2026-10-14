package com.acme.finance.closeops.periodclose.window;

/** How screens and exports show a period close exception. */
public record PeriodCloseExceptionView(
        String codeText,
        String title,
        String tenorDays,
        String attempts,
        String windowDays,
        String graceDays,
        String category,
        String costCenter,
        String statusLabel) {}
