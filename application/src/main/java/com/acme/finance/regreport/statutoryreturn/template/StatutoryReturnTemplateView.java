package com.acme.finance.regreport.statutoryreturn.template;

/** How screens and exports show a statutory return template. */
public record StatutoryReturnTemplateView(
        String code,
        String title,
        String priority,
        String entityCode,
        String retries,
        String summary,
        String threshold,
        String statusLabel) {}
