package com.acme.finance.regreport.validation.target;

/** How screens and exports show a validation draft. */
public record ValidationDraftView(
        String code,
        String nameText,
        String ownerId,
        String graceDays,
        String interestRateText,
        String costCenter,
        String bookingDate,
        String weight,
        String label,
        String retries,
        String amount,
        String statusLabel) {}
