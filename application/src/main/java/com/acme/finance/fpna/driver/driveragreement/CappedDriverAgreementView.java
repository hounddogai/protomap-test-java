package com.acme.finance.fpna.driver.driveragreement;

/** How screens and exports show a capped driver agreement. */
public record CappedDriverAgreementView(
        String code,
        String title,
        String minimum,
        String summary,
        String updatedAt,
        String externalRefText,
        String currency,
        String amountText,
        String tenorDays,
        String segment,
        String costCenter,
        String statusLabel) {}
