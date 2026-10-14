package com.acme.finance.regreport.attestation.window;

/** How screens and exports show a attestation window. */
public record AttestationWindowView(
        String codeText,
        String title,
        String localeText,
        String fxRate,
        String exposure,
        String rate,
        String statusLabel) {}
