package com.acme.finance.leasing.rightofuse.userollup;

/** How screens and exports show a right of use score. */
public record RightOfUseScoreView(
        String code,
        String nameText,
        String amount,
        String discountText,
        String categoryText,
        String ledgerCode,
        String labelText,
        String statusLabel) {}
