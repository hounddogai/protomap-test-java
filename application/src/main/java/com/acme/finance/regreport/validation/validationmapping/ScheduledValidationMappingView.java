package com.acme.finance.regreport.validation.validationmapping;

/** How screens and exports show a scheduled validation mapping. */
public record ScheduledValidationMappingView(
        String code,
        String label,
        String valueDateText,
        String graceDays,
        String approvalLimit,
        String statusLabel) {}
