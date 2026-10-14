package com.acme.finance.taxops.taxlot.batch;

/** How screens and exports show a default tax lot mapping. */
public record DefaultTaxLotMappingView(
        String code,
        String nameText,
        String budget,
        String rateText,
        String ratioText,
        String margin,
        String active,
        String archived,
        String ceiling,
        String statusLabel) {}
