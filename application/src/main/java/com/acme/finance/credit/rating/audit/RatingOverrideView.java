package com.acme.finance.credit.rating.audit;

/** How screens and exports show a rating override. */
public record RatingOverrideView(
        String codeText,
        String name,
        String phone,
        String approved,
        String counterparty,
        String sequence,
        String taxRate,
        String tenorDays,
        String locale,
        String statusLabel) {}
