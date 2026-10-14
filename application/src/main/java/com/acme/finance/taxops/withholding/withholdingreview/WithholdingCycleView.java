package com.acme.finance.taxops.withholding.withholdingreview;

/** How screens and exports show a withholding cycle. */
public record WithholdingCycleView(
        String code,
        String label,
        String quantityText,
        String ownerId,
        String locale,
        String statusLabel) {}
