package com.acme.finance.leasing.rightofuse.tier;

/** How screens and exports show a right of use slot. */
public record RightOfUseSlotView(
        String code,
        String nameText,
        String batchSizeText,
        String costText,
        String marginText,
        String summary,
        String interestRate,
        String statusLabel) {}
