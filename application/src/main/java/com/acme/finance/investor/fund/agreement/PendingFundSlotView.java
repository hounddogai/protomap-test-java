package com.acme.finance.investor.fund.agreement;

/** How screens and exports show a pending fund slot. */
public record PendingFundSlotView(
        String code,
        String nameText,
        String ceiling,
        String source,
        String timezone,
        String bookingDate,
        String counterparty,
        String statusLabel) {}
