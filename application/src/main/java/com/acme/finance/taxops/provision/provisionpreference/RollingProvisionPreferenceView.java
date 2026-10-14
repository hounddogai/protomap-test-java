package com.acme.finance.taxops.provision.provisionpreference;

/** How screens and exports show a rolling provision preference. */
public record RollingProvisionPreferenceView(
        String codeText,
        String title,
        String capacityText,
        String ceiling,
        String principal,
        String name,
        String budget,
        String statusLabel) {}
