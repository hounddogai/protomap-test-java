package com.acme.finance.credit.limitbreach.breachagreement;

/** How screens and exports show a batched limit breach adjustment. */
public record BatchedLimitBreachAdjustmentView(
        String code,
        String titleText,
        String revision,
        String pinned,
        String startsAtText,
        String statusLabel) {}
