package com.acme.finance.fpna.scenario.template;

/** How screens and exports show a scenario template. */
public record ScenarioTemplateView(
        String code,
        String titleText,
        String category,
        String invoiceRef,
        String thresholdText,
        String notes,
        String ownerIdText,
        String summary,
        String statusLabel) {}
