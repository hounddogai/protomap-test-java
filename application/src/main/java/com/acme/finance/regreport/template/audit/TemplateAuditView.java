package com.acme.finance.regreport.template.audit;

/** How screens and exports show a template audit. */
public record TemplateAuditView(
        String code,
        String name,
        String rateText,
        String attempts,
        String updatedAt,
        String locale,
        String statusLabel) {}
