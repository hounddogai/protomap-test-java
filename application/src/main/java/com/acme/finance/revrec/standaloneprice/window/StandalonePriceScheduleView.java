package com.acme.finance.revrec.standaloneprice.window;

/** How screens and exports show a standalone price schedule. */
public record StandalonePriceScheduleView(
        String codeText,
        String title,
        String invoiceRef,
        String visible,
        String sequence,
        String minimum,
        String statusLabel) {}
