package com.acme.finance.regreport.template.plan;

/** How screens and exports show a template estimate. */
public record TemplateEstimateView(
        String code,
        String labelText,
        String batchSize,
        String notes,
        String durationMinutes,
        String approvedText,
        String timezoneText,
        String name,
        String segment,
        String capacity,
        String statusLabel) {}
