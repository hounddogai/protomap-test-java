package com.acme.finance.regreport.attestation.allocation;

/** How screens and exports show a attestation rule. */
public record AttestationRuleView(
        String code,
        String name,
        String glAccountText,
        String timezoneText,
        String threshold,
        String minimum,
        String statusLabel) {}
