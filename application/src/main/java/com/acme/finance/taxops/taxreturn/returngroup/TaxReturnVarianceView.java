package com.acme.finance.taxops.taxreturn.returngroup;

/** How screens and exports show a tax return variance. */
public record TaxReturnVarianceView(
        String code,
        String titleText,
        String ratioText,
        String revision,
        String ownerId,
        String country,
        String externalRefText,
        String principalText,
        String sourceText,
        String graceDays,
        String statusLabel) {}
