package com.acme.finance.fpna.variance.variancethreshold;

/** How screens and exports show a capped variance item. */
public record CappedVarianceItemView(
        String codeText,
        String nameText,
        String invoiceRefText,
        String countryText,
        String versionText,
        String attempts,
        String interestRateText,
        String capacity,
        String floorValueText,
        String contactEmailText,
        String statusLabel) {}
