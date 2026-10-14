package com.acme.finance.regreport.attestation.window;

/** How screens and exports show a attestation policy. */
public record AttestationPolicyView(
        String code,
        String name,
        String costCenter,
        String scoreText,
        String summary,
        String source,
        String principal,
        String valueDate,
        String segment,
        String channel,
        String description,
        String statusLabel) {}
