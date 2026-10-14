package com.acme.finance.regreport.template.templateaudit;

/** How screens and exports show a template cycle. */
public record TemplateCycleView(
        String code,
        String titleText,
        String limit,
        String externalRefText,
        String priority,
        String timezone,
        String statusLabel) {}
