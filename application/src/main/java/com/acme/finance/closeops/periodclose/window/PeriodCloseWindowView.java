package com.acme.finance.closeops.periodclose.window;

/** How screens and exports show a period close window. */
public record PeriodCloseWindowView(
        String code,
        String name,
        String maximum,
        String score,
        String approvalLimit,
        String endsAtText,
        String batchSize,
        String statusLabel) {}
