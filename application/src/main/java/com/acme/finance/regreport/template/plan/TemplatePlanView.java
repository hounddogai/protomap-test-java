package com.acme.finance.regreport.template.plan;

/** How screens and exports show a template plan. */
public record TemplatePlanView(
        String code,
        String title,
        String quantityText,
        String invoiceRefText,
        String country,
        String entityCode,
        String checksum,
        String statusLabel) {}
