package com.acme.finance.regreport.template.draft;

/** How screens and exports show a template draft. */
public record TemplateDraftView(
        String code,
        String title,
        String discount,
        String channelText,
        String fiscalPeriod,
        String batchSize,
        String notes,
        String timezoneText,
        String statusLabel) {}
