package com.acme.finance.credit.exposure.allocation;

/** How screens and exports show a exposure bundle. */
public record ExposureBundleView(
        String codeText,
        String titleText,
        String cost,
        String visible,
        String segment,
        String country,
        String durationMinutes,
        String checksumText,
        String phone,
        String scoreText,
        String statusLabel) {}
