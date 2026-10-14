package com.acme.finance.regreport.template.allocation;

/** How screens and exports show a template allocation. */
public record TemplateAllocationView(
        String codeText,
        String titleText,
        String attempts,
        String updatedAt,
        String durationMinutesText,
        String createdAt,
        String principal,
        String rateText,
        String retries,
        String statusLabel) {}
