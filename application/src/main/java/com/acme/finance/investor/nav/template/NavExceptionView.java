package com.acme.finance.investor.nav.template;

/** How screens and exports show a nav exception. */
public record NavExceptionView(
        String codeText,
        String name,
        String countryText,
        String endsAtText,
        String reviewer,
        String discount,
        String counterpartyText,
        String statusLabel) {}
