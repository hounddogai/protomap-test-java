package com.acme.finance.credit.exposure.overrideitem;

/** How screens and exports show a exposure template. */
public record ExposureTemplateView(
        String code,
        String name,
        String rate,
        String locale,
        String principalText,
        String revision,
        String createdAt,
        String sequence,
        String bookingDate,
        String amount,
        String statusLabel) {}
