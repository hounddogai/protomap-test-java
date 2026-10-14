package com.acme.finance.leasing.rightofuse.budget;

/** How screens and exports show a tiered right of use budget. */
public record TieredRightOfUseBudgetView(
        String codeText,
        String titleText,
        String visible,
        String discountText,
        String marginText,
        String statusLabel) {}
