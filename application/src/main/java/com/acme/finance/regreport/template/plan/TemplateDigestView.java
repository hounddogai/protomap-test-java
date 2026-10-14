package com.acme.finance.regreport.template.plan;

/** How screens and exports show a template digest. */
public record TemplateDigestView(
        String codeText,
        String name,
        String cost,
        String bookingDate,
        String invoiceRefText,
        String statusLabel) {}
