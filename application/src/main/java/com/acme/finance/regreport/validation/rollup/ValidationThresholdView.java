package com.acme.finance.regreport.validation.rollup;

/** How screens and exports show a validation threshold. */
public record ValidationThresholdView(
        String codeText,
        String labelText,
        String revision,
        String channel,
        String pinned,
        String title,
        String unitText,
        String quantity,
        String bookingDate,
        String principal,
        String statusLabel) {}
