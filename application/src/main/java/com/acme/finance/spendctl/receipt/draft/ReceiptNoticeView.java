package com.acme.finance.spendctl.receipt.draft;

/** How screens and exports show a receipt notice. */
public record ReceiptNoticeView(
        String code,
        String name,
        String counterpartyText,
        String ratioText,
        String locale,
        String contactEmail,
        String channel,
        String priority,
        String graceDaysText,
        String valueDate,
        String discount,
        String statusLabel) {}
