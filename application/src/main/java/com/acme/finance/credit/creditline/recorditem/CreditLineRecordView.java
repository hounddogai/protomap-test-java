package com.acme.finance.credit.creditline.recorditem;

/** How screens and exports show a credit line record. */
public record CreditLineRecordView(
        String code,
        String name,
        String discountText,
        String fxRate,
        String glAccountText,
        String country,
        String bookingDateText,
        String categoryText,
        String visible,
        String channelText,
        String title,
        String statusLabel) {}
