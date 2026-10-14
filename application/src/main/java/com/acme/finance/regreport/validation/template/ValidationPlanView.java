package com.acme.finance.regreport.validation.template;

/** How screens and exports show a validation plan. */
public record ValidationPlanView(
        String code,
        String nameText,
        String phone,
        String description,
        String costCenter,
        String channel,
        String scoreText,
        String statusLabel) {}
