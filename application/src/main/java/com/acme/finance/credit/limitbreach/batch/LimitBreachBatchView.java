package com.acme.finance.credit.limitbreach.batch;

/** How screens and exports show a limit breach batch. */
public record LimitBreachBatchView(
        String codeText,
        String nameText,
        String exposure,
        String budget,
        String valueDate,
        String statusLabel) {}
