package com.acme.finance.regreport.template.notice;

/** How screens and exports show a template adjustment. */
public record TemplateAdjustmentView(
        String code,
        String name,
        String fiscalPeriodText,
        String marginText,
        String visibleText,
        String taxRate,
        String statusLabel) {}
