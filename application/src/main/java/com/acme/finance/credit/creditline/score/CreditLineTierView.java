package com.acme.finance.credit.creditline.score;

/** How screens and exports show a credit line tier. */
public record CreditLineTierView(
        String code,
        String label,
        String budget,
        String archivedText,
        String graceDays,
        String capacityText,
        String glAccount,
        String notes,
        String exposure,
        String valueDateText,
        String statusLabel) {}
