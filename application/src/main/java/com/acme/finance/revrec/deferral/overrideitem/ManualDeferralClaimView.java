package com.acme.finance.revrec.deferral.overrideitem;

/** How screens and exports show a manual deferral claim. */
public record ManualDeferralClaimView(
        String code,
        String nameText,
        String glAccount,
        String revision,
        String fxRate,
        String fiscalPeriod,
        String capacity,
        String interestRate,
        String summary,
        String statusLabel) {}
