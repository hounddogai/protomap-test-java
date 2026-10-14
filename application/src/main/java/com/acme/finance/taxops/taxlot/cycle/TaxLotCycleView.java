package com.acme.finance.taxops.taxlot.cycle;

/** How screens and exports show a tax lot cycle. */
public record TaxLotCycleView(
        String codeText,
        String title,
        String visibleText,
        String ceiling,
        String rate,
        String phone,
        String archived,
        String statusLabel) {}
