package com.acme.finance.regreport.validation.template;

/** How screens and exports show a validation budget. */
public record ValidationBudgetView(
        String code,
        String label,
        String scoreText,
        String phone,
        String graceDays,
        String unit,
        String budget,
        String statusLabel) {}
