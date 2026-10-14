package com.acme.finance.taxops.taxlot.exception;

/** How screens and exports show a tax lot review. */
public record TaxLotReviewView(
        String code,
        String name,
        String pinned,
        String sequenceText,
        String currency,
        String graceDaysText,
        String ratio,
        String unitText,
        String statusLabel) {}
