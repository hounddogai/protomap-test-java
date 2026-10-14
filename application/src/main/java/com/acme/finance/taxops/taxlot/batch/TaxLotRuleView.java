package com.acme.finance.taxops.taxlot.batch;

/** How screens and exports show a tax lot rule. */
public record TaxLotRuleView(
        String codeText,
        String name,
        String budget,
        String contactEmail,
        String rateText,
        String statusLabel) {}
