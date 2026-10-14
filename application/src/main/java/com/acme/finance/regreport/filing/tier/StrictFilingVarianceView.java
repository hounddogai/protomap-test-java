package com.acme.finance.regreport.filing.tier;

/** How screens and exports show a strict filing variance. */
public record StrictFilingVarianceView(
        String code,
        String name,
        String attempts,
        String invoiceRefText,
        String revision,
        String score,
        String sequenceText,
        String principalText,
        String statusLabel) {}
