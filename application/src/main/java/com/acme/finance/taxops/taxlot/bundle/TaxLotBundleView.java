package com.acme.finance.taxops.taxlot.bundle;

/** How screens and exports show a tax lot bundle. */
public record TaxLotBundleView(
        String codeText,
        String titleText,
        String archivedText,
        String createdAt,
        String attempts,
        String visible,
        String fiscalPeriod,
        String batchSize,
        String ledgerCodeText,
        String statusLabel) {}
