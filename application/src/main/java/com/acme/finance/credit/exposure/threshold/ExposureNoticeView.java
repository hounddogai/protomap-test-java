package com.acme.finance.credit.exposure.threshold;

/** How screens and exports show a exposure notice. */
public record ExposureNoticeView(
        String code,
        String title,
        String expiresAtText,
        String marginText,
        String minimum,
        String currency,
        String statusLabel) {}
