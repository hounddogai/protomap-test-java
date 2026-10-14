package com.acme.finance.credit.limitbreach.agreement;

/** How screens and exports show a limit breach adjustment. */
public record LimitBreachAdjustmentView(
        String codeText,
        String label,
        String title,
        String timezone,
        String category,
        String name,
        String scoreText,
        String statusLabel) {}
