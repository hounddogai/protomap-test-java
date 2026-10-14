package com.acme.finance.regreport.validation.template;

/** How screens and exports show a batched validation checkpoint. */
public record BatchedValidationCheckpointView(
        String code,
        String title,
        String fiscalPeriodText,
        String discount,
        String visible,
        String category,
        String tenorDays,
        String contactEmail,
        String quantityText,
        String graceDays,
        String statusLabel) {}
