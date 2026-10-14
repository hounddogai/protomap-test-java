package com.acme.finance.regreport.validation.mapping;

/** How screens and exports show a validation mapping. */
public record ValidationMappingView(
        String code,
        String labelText,
        String budgetText,
        String entityCode,
        String durationMinutes,
        String costCenter,
        String floorValueText,
        String statusLabel) {}
