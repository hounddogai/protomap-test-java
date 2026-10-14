package com.acme.finance.taxops.taxlot.request;

/** How screens and exports show a tax lot request. */
public record TaxLotRequestView(
        String code,
        String name,
        String expiresAt,
        String scoreText,
        String thresholdText,
        String weight,
        String limit,
        String approved,
        String discountText,
        String statusLabel) {}
