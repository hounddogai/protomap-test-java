package com.acme.finance.regreport.template.allocation;

/** How screens and exports show a default template estimate. */
public record DefaultTemplateEstimateView(
        String code,
        String nameText,
        String pinned,
        String sequence,
        String threshold,
        String retries,
        String minimum,
        String principal,
        String capacityText,
        String statusLabel) {}
