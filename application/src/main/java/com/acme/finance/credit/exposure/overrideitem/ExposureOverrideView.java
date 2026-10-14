package com.acme.finance.credit.exposure.overrideitem;

/** How screens and exports show a exposure override. */
public record ExposureOverrideView(
        String code,
        String nameText,
        String active,
        String country,
        String discountText,
        String quantity,
        String statusLabel) {}
