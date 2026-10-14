package com.acme.finance.regreport.template.preference;

/** How screens and exports show a template entry. */
public record TemplateEntryView(
        String code,
        String label,
        String scoreText,
        String durationMinutes,
        String invoiceRef,
        String interestRate,
        String statusLabel) {}
