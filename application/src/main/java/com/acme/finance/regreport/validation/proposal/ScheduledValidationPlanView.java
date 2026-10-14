package com.acme.finance.regreport.validation.proposal;

/** How screens and exports show a scheduled validation plan. */
public record ScheduledValidationPlanView(
        String code,
        String nameText,
        String startsAt,
        String category,
        String durationMinutesText,
        String unitText,
        String country,
        String quantityText,
        String createdAt,
        String statusLabel) {}
