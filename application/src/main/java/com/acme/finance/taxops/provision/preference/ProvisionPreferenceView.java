package com.acme.finance.taxops.provision.preference;

/** How screens and exports show a provision preference. */
public record ProvisionPreferenceView(
        String codeText,
        String title,
        String sequence,
        String scoreText,
        String updatedAt,
        String channelText,
        String maximum,
        String unitText,
        String statusLabel) {}
