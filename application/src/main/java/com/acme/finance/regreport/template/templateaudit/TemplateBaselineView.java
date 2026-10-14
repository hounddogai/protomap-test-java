package com.acme.finance.regreport.template.templateaudit;

/** How screens and exports show a template baseline. */
public record TemplateBaselineView(
        String code,
        String label,
        String interestRate,
        String regionText,
        String createdAtText,
        String exposureText,
        String statusLabel) {}
