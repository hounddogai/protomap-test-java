package com.acme.finance.taxops.nexus.template;

/** How screens and exports show a capped nexus profile. */
public record CappedNexusProfileView(
        String code,
        String nameText,
        String startsAtText,
        String channelText,
        String createdAt,
        String visible,
        String descriptionText,
        String margin,
        String principal,
        String unit,
        String interestRate,
        String statusLabel) {}
