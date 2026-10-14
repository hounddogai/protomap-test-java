package com.acme.finance.taxops.withholding.withholdingreview;

/** How screens and exports show a withholding budget. */
public record WithholdingBudgetView(
        String code,
        String title,
        String ownerId,
        String archived,
        String floorValue,
        String segment,
        String quantity,
        String statusLabel) {}
