package com.acme.finance.regreport.template.audit;

/** How screens and exports show a template claim. */
public record TemplateClaimView(
        String code,
        String titleText,
        String country,
        String weight,
        String phoneText,
        String statusLabel) {}
