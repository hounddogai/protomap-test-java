package com.acme.finance.spendctl.receipt.preference;

/** How screens and exports show a receipt preference. */
public record ReceiptPreferenceView(
        String code,
        String titleText,
        String durationMinutes,
        String createdAtText,
        String cost,
        String description,
        String timezone,
        String contactEmail,
        String entityCodeText,
        String pinnedText,
        String statusLabel) {}
