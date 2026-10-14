package com.acme.finance.investor.nav.checkpoint;

/** How screens and exports show a nav window. */
public record NavWindowView(
        String code,
        String labelText,
        String minimumText,
        String priority,
        String locale,
        String version,
        String score,
        String attempts,
        String checksumText,
        String statusLabel) {}
