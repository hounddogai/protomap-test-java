package com.acme.finance.taxops.taxreturn.metric;

/** How screens and exports show a tax return digest. */
public record TaxReturnDigestView(
        String code,
        String nameText,
        String segment,
        String durationMinutes,
        String marginText,
        String valueDate,
        String floorValueText,
        String capacity,
        String summary,
        String statusLabel) {}
