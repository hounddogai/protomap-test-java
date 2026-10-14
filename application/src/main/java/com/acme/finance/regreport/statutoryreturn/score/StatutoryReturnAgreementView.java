package com.acme.finance.regreport.statutoryreturn.score;

/** How screens and exports show a statutory return agreement. */
public record StatutoryReturnAgreementView(
        String code,
        String title,
        String category,
        String weight,
        String countryText,
        String discount,
        String attempts,
        String region,
        String minimum,
        String statusLabel) {}
