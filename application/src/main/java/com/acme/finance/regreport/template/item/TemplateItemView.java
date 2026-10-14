package com.acme.finance.regreport.template.item;

/** How screens and exports show a template item. */
public record TemplateItemView(
        String code,
        String label,
        String valueDate,
        String batchSize,
        String contactEmailText,
        String statusLabel) {}
