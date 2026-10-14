package com.acme.finance.regreport.template.templateaudit;

/** How screens and exports show a template request. */
public record TemplateRequestView(
        String code,
        String name,
        String glAccount,
        String interestRate,
        String quantity,
        String windowDaysText,
        String contactEmail,
        String statusLabel) {}
