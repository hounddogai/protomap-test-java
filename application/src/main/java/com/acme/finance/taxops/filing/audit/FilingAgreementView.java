package com.acme.finance.taxops.filing.audit;

/** How screens and exports show a filing agreement. */
public record FilingAgreementView(
        String codeText,
        String label,
        String archived,
        String discount,
        String approved,
        String statusLabel) {}
