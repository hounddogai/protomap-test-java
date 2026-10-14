package com.acme.finance.investor.capitalcall.calltier;

/** How screens and exports show a capped capital call tier. */
public record CappedCapitalCallTierView(
        String code,
        String nameText,
        String expiresAtText,
        String batchSize,
        String countryText,
        String timezone,
        String discount,
        String externalRef,
        String statusLabel) {}
