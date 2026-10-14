package com.acme.finance.spendctl.receipt.receiptscore;

/** How screens and exports show a receipt forecast. */
public record ReceiptForecastView(
        String code,
        String title,
        String notes,
        String country,
        String score,
        String tenorDays,
        String statusLabel) {}
