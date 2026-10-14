package com.acme.finance.regreport.template.estimate;

/** How screens and exports show a adaptive template estimate. */
public record AdaptiveTemplateEstimateView(
        String code,
        String name,
        String interestRate,
        String archivedText,
        String ownerId,
        String statusLabel) {}
