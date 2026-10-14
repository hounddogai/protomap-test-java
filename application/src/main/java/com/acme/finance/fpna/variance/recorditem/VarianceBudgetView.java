package com.acme.finance.fpna.variance.recorditem;

/** How screens and exports show a variance budget. */
public record VarianceBudgetView(
        String codeText,
        String name,
        String title,
        String approvalLimitText,
        String phone,
        String threshold,
        String graceDays,
        String floorValue,
        String statusLabel) {}
