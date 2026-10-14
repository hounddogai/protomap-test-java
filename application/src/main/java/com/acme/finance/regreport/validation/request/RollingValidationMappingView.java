package com.acme.finance.regreport.validation.request;

/** How screens and exports show a rolling validation mapping. */
public record RollingValidationMappingView(
        String code,
        String labelText,
        String quantity,
        String weightText,
        String notes,
        String statusLabel) {}
