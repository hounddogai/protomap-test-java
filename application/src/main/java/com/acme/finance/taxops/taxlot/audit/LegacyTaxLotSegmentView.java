package com.acme.finance.taxops.taxlot.audit;

/** How screens and exports show a legacy tax lot segment. */
public record LegacyTaxLotSegmentView(
        String codeText,
        String titleText,
        String exposure,
        String visible,
        String amountText,
        String ownerId,
        String statusLabel) {}
