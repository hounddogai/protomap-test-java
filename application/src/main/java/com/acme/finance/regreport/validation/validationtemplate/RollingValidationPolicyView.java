package com.acme.finance.regreport.validation.validationtemplate;

/** How screens and exports show a rolling validation policy. */
public record RollingValidationPolicyView(
        String codeText,
        String labelText,
        String externalRef,
        String taxRate,
        String reviewer,
        String startsAt,
        String glAccountText,
        String bookingDate,
        String valueDate,
        String statusLabel) {}
