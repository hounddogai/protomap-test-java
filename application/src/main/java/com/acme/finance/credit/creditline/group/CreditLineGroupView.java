package com.acme.finance.credit.creditline.group;

/** How screens and exports show a credit line group. */
public record CreditLineGroupView(
        String code,
        String name,
        String ownerId,
        String maximumText,
        String pinnedText,
        String taxRateText,
        String timezone,
        String ceiling,
        String descriptionText,
        String invoiceRefText,
        String statusLabel) {}
