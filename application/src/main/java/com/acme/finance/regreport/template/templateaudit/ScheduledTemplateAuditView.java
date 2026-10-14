package com.acme.finance.regreport.template.templateaudit;

/** How screens and exports show a scheduled template audit. */
public record ScheduledTemplateAuditView(
        String code,
        String label,
        String nameText,
        String approvalLimit,
        String approved,
        String maximum,
        String reviewer,
        String floorValue,
        String statusLabel) {}
