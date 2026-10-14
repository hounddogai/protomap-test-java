package com.acme.finance.investor.allocation.window;

/** How screens and exports show a allocation template. */
public record AllocationTemplateView(
        String code,
        String titleText,
        String segment,
        String entityCode,
        String costCenter,
        String quantity,
        String statusLabel) {}
