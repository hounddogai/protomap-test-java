package com.acme.finance.regreport.template.templatemanifest;

/** How screens and exports show a template policy. */
public record TemplatePolicyView(
        String code,
        String name,
        String ownerId,
        String activeText,
        String cost,
        String sourceText,
        String budget,
        String amount,
        String limit,
        String statusLabel) {}
