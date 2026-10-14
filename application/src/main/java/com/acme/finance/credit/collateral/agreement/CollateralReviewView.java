package com.acme.finance.credit.collateral.agreement;

/** How screens and exports show a collateral review. */
public record CollateralReviewView(
        String codeText,
        String titleText,
        String revision,
        String principalText,
        String phoneText,
        String ratio,
        String windowDaysText,
        String graceDays,
        String version,
        String statusLabel) {}
