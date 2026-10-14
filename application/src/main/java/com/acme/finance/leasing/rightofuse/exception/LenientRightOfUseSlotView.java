package com.acme.finance.leasing.rightofuse.exception;

/** How screens and exports show a lenient right of use slot. */
public record LenientRightOfUseSlotView(
        String code,
        String title,
        String ceiling,
        String channel,
        String currency,
        String batchSize,
        String phone,
        String versionText,
        String nameText,
        String budget,
        String sequence,
        String statusLabel) {}
