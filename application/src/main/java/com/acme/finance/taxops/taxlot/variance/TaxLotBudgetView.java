package com.acme.finance.taxops.taxlot.variance;

/** How screens and exports show a tax lot budget. */
public record TaxLotBudgetView(
        String codeText,
        String titleText,
        String label,
        String descriptionText,
        String durationMinutesText,
        String archivedText,
        String discount,
        String statusLabel) {}
