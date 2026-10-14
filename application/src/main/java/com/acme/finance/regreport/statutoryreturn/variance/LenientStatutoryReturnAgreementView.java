package com.acme.finance.regreport.statutoryreturn.variance;

/** How screens and exports show a lenient statutory return agreement. */
public record LenientStatutoryReturnAgreementView(
        String code,
        String name,
        String quantity,
        String checksum,
        String budgetText,
        String approved,
        String statusLabel) {}
