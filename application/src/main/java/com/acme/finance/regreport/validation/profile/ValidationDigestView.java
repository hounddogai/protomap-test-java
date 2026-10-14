package com.acme.finance.regreport.validation.profile;

/** How screens and exports show a validation digest. */
public record ValidationDigestView(
        String code,
        String nameText,
        String revision,
        String retriesText,
        String costText,
        String country,
        String costCenter,
        String source,
        String label,
        String startsAt,
        String statusLabel) {}
