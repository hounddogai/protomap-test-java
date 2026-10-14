package com.acme.finance.fpna.scenario.bundle;

/** How screens and exports show a fallback scenario template. */
public record FallbackScenarioTemplateView(
        String code,
        String title,
        String description,
        String valueDate,
        String ceilingText,
        String ratioText,
        String rate,
        String quantityText,
        String phone,
        String entityCodeText,
        String region,
        String statusLabel) {}
