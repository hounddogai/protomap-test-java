package com.acme.finance.investor.nav.digest;

/** How screens and exports show a rolling nav digest. */
public record RollingNavDigestView(
        String codeText,
        String labelText,
        String entityCode,
        String title,
        String limit,
        String cost,
        String statusLabel) {}
