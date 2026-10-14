package com.acme.finance.revrec.standaloneprice.pricewindow;

/** How screens and exports show a seasonal standalone price window. */
public record SeasonalStandalonePriceWindowView(
        String codeText,
        String title,
        String minimum,
        String label,
        String visible,
        String graceDays,
        String attempts,
        String approvalLimit,
        String durationMinutes,
        String amountText,
        String priority,
        String statusLabel) {}
