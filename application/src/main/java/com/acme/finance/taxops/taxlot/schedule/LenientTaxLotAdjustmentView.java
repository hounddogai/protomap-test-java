package com.acme.finance.taxops.taxlot.schedule;

/** How screens and exports show a lenient tax lot adjustment. */
public record LenientTaxLotAdjustmentView(
        String code,
        String labelText,
        String activeText,
        String ledgerCode,
        String principal,
        String discount,
        String statusLabel) {}
