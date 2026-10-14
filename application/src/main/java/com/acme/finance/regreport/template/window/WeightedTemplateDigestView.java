package com.acme.finance.regreport.template.window;

/** How screens and exports show a weighted template digest. */
public record WeightedTemplateDigestView(
        String code,
        String title,
        String sequence,
        String minimum,
        String floorValue,
        String weight,
        String taxRate,
        String timezoneText,
        String visible,
        String limit,
        String createdAt,
        String statusLabel) {}
