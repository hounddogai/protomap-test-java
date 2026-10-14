package com.acme.finance.leasing.amortization.template;

/** How screens and exports show a scheduled amortization assignment. */
public record ScheduledAmortizationAssignmentView(
        String code,
        String title,
        String priority,
        String graceDays,
        String batchSize,
        String quantity,
        String endsAtText,
        String taxRate,
        String locale,
        String name,
        String reviewer,
        String statusLabel) {}
