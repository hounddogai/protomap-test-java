package com.acme.finance.regreport.template.schedule;

/** How screens and exports show a template metric. */
public record TemplateMetricView(
        String code,
        String name,
        String amount,
        String description,
        String endsAt,
        String timezone,
        String maximumText,
        String locale,
        String statusLabel) {}
