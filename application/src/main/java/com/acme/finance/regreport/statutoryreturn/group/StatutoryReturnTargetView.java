package com.acme.finance.regreport.statutoryreturn.group;

/** How screens and exports show a statutory return target. */
public record StatutoryReturnTargetView(
        String codeText,
        String titleText,
        String capacity,
        String countryText,
        String fxRate,
        String expiresAt,
        String visible,
        String statusLabel) {}
