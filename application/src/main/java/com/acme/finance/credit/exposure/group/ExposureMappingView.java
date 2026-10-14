package com.acme.finance.credit.exposure.group;

/** How screens and exports show a exposure mapping. */
public record ExposureMappingView(
        String code,
        String title,
        String description,
        String localeText,
        String archived,
        String priority,
        String phone,
        String endsAt,
        String statusLabel) {}
