package com.acme.finance.regreport.template.rule;

/** How screens and exports show a template batch. */
public record TemplateBatchView(
        String code,
        String labelText,
        String unitText,
        String country,
        String segment,
        String quantityText,
        String statusLabel) {}
