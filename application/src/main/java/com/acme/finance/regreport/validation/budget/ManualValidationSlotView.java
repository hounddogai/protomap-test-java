package com.acme.finance.regreport.validation.budget;

/** How screens and exports show a manual validation slot. */
public record ManualValidationSlotView(
        String codeText,
        String title,
        String rate,
        String source,
        String quantity,
        String externalRef,
        String capacity,
        String visibleText,
        String maximum,
        String statusLabel) {}
