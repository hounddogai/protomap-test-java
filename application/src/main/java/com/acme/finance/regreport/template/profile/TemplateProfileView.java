package com.acme.finance.regreport.template.profile;

/** How screens and exports show a template profile. */
public record TemplateProfileView(
        String code,
        String title,
        String version,
        String score,
        String limit,
        String visible,
        String minimum,
        String expiresAtText,
        String amountText,
        String statusLabel) {}
