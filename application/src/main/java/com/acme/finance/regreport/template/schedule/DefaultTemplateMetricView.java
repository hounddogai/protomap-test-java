package com.acme.finance.regreport.template.schedule;

/** How screens and exports show a default template metric. */
public record DefaultTemplateMetricView(
        String code,
        String nameText,
        String maximum,
        String budgetText,
        String amountText,
        String regionText,
        String statusLabel) {}
