package com.acme.finance.regreport.template.schedule;

/** How screens and exports show a template review. */
public record TemplateReviewView(
        String codeText,
        String name,
        String startsAtText,
        String ceiling,
        String fiscalPeriodText,
        String expiresAt,
        String segmentText,
        String statusLabel) {}
