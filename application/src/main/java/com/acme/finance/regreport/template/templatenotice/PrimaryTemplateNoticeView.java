package com.acme.finance.regreport.template.templatenotice;

/** How screens and exports show a primary template notice. */
public record PrimaryTemplateNoticeView(
        String codeText,
        String label,
        String countryText,
        String counterparty,
        String durationMinutesText,
        String activeText,
        String statusLabel) {}
