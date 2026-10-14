package com.acme.finance.investor.nav.template;

/** How screens and exports show a primary nav template. */
public record PrimaryNavTemplateView(
        String codeText,
        String title,
        String approved,
        String glAccountText,
        String phone,
        String sourceText,
        String score,
        String entityCode,
        String statusLabel) {}
