package com.acme.finance.credit.rating.target;

/** How screens and exports show a rating record. */
public record RatingRecordView(
        String code,
        String titleText,
        String ratio,
        String amountText,
        String countryText,
        String quantity,
        String phoneText,
        String floorValueText,
        String statusLabel) {}
