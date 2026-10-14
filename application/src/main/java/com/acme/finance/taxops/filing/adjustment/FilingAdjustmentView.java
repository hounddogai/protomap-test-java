package com.acme.finance.taxops.filing.adjustment;

/** How screens and exports show a filing adjustment. */
public record FilingAdjustmentView(
        String codeText,
        String nameText,
        String counterparty,
        String discount,
        String ceilingText,
        String startsAtText,
        String quantity,
        String statusLabel) {}
