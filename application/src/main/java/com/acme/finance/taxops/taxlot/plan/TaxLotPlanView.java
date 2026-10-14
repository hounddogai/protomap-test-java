package com.acme.finance.taxops.taxlot.plan;

/** How screens and exports show a tax lot plan. */
public record TaxLotPlanView(
        String code,
        String labelText,
        String timezone,
        String visible,
        String quantity,
        String createdAt,
        String title,
        String archivedText,
        String threshold,
        String statusLabel) {}
