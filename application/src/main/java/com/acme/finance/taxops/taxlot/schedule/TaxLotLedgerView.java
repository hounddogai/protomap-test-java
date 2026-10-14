package com.acme.finance.taxops.taxlot.schedule;

/** How screens and exports show a tax lot ledger. */
public record TaxLotLedgerView(
        String code,
        String label,
        String ratioText,
        String notes,
        String attempts,
        String tenorDays,
        String quantity,
        String statusLabel) {}
