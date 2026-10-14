package com.acme.finance.credit.rating.overrideitem;

/** How screens and exports show a capped rating override. */
public record CappedRatingOverrideView(
        String code,
        String labelText,
        String weight,
        String tenorDays,
        String taxRate,
        String statusLabel) {}
