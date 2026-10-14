package com.acme.finance.investor.nav.recorditem;

/** How screens and exports show a fallback nav template. */
public record FallbackNavTemplateView(
        String codeText,
        String titleText,
        String currency,
        String rate,
        String entityCodeText,
        String sequence,
        String statusLabel) {}
