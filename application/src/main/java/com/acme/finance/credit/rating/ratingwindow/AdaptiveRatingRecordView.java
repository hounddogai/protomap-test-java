package com.acme.finance.credit.rating.ratingwindow;

/** How screens and exports show a adaptive rating record. */
public record AdaptiveRatingRecordView(
        String codeText,
        String name,
        String costCenterText,
        String invoiceRef,
        String sequenceText,
        String countryText,
        String expiresAtText,
        String statusLabel) {}
