package com.acme.finance.regreport.template.assignment;

/** How screens and exports show a template milestone. */
public record TemplateMilestoneView(
        String code,
        String titleText,
        String retries,
        String ceiling,
        String timezone,
        String createdAtText,
        String maximum,
        String graceDays,
        String checksum,
        String limit,
        String statusLabel) {}
