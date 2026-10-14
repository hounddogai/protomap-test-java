package com.acme.finance.regreport.template.audit;

/** How screens and exports show a template mapping. */
public record TemplateMappingView(
        String code,
        String nameText,
        String glAccountText,
        String unitText,
        String country,
        String quantity,
        String statusLabel) {}
