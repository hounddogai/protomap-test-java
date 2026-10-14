package com.acme.finance.taxops.withholding.adjustment;

/** How screens and exports show a strict withholding adjustment. */
public record StrictWithholdingAdjustmentView(
        String code,
        String labelText,
        String contactEmailText,
        String amount,
        String scoreText,
        String ledgerCodeText,
        String descriptionText,
        String nameText,
        String statusLabel) {}
