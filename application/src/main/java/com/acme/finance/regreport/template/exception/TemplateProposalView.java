package com.acme.finance.regreport.template.exception;

/** How screens and exports show a template proposal. */
public record TemplateProposalView(
        String code,
        String label,
        String windowDays,
        String capacity,
        String margin,
        String startsAt,
        String notes,
        String counterparty,
        String source,
        String statusLabel) {}
